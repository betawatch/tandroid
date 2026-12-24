// default package

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class e32 extends i22 implements tw7, nb4 {
    public final mn0 J;
    public final FrameLayout K;
    public final m22 L;
    public final za M;
    public final s22 N;
    public final rm3 O;
    public String P;
    public int Q;
    public boolean R;
    public boolean S;
    public ArrayList T;
    public final HashSet U;
    public final kk7 V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public b32 c0;
    public fc7 d0;
    public final boolean e0;
    public final byte f0;
    public final byte g0;
    public final v22 h0;
    public int i0;
    public int j0;
    public String k0;
    public boolean l0;
    public final v22 m0;
    public int n0;
    public boolean o0;
    public int p0;
    public String q0;
    public final v22 r0;
    public boolean s0;
    public TLRPC.User t0;
    public boolean u0;
    public boolean v0;
    public String w0;
    public int x0;
    public boolean y0;

    /* JADX WARN: Type inference failed for: r0v7, types: [v22] */
    /* JADX WARN: Type inference failed for: r3v1, types: [v22] */
    /* JADX WARN: Type inference failed for: r3v2, types: [v22] */
    public e32(u22 u22Var, k0c k0cVar, Context context) {
        super(u22Var, k0cVar, context);
        ViewGroup viewGroup;
        this.J = new mn0(0, this, a73.h, 380L, false);
        this.Q = -1;
        this.T = new ArrayList();
        this.U = new HashSet();
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        final byte b = 1;
        this.e0 = true;
        final byte b2 = 2;
        this.f0 = (byte) 2;
        final byte b3 = 3;
        this.g0 = (byte) 3;
        final byte b4 = 0;
        this.h0 = new Runnable(this) { // from class: v22
            public final /* synthetic */ e32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b4) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.g3.O(true);
                        if (!canScrollVertically) {
                            zaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.f3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        e32 e32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    nv6 nv6Var = new nv6();
                                    query.getInt(0);
                                    nv6Var.a = query.getString(1);
                                    nv6Var.b = query.getString(2);
                                    nv6Var.d = query.getString(3);
                                    nv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(nv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = znc.h(e32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = nv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = uf4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = nv6Var.c;
                                    tL_documentAttributeAudio.title = nv6Var.b;
                                    tL_documentAttributeAudio.performer = nv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    nv6Var.e = new fc7(e32Var.d.N2, tL_message, false, true);
                                    o10 a = o10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            nv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            nv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(nv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        bm.g3(new dz1(e32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        e32 e32Var2 = this.b;
                        e32Var2.c0();
                        e32Var2.N.invalidate();
                        e32Var2.d.q1(e32Var2, 0);
                        return;
                }
            }
        };
        this.j0 = -1;
        this.m0 = new Runnable(this) { // from class: v22
            public final /* synthetic */ e32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.g3.O(true);
                        if (!canScrollVertically) {
                            zaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.f3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        e32 e32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    nv6 nv6Var = new nv6();
                                    query.getInt(0);
                                    nv6Var.a = query.getString(1);
                                    nv6Var.b = query.getString(2);
                                    nv6Var.d = query.getString(3);
                                    nv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(nv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = znc.h(e32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = nv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = uf4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = nv6Var.c;
                                    tL_documentAttributeAudio.title = nv6Var.b;
                                    tL_documentAttributeAudio.performer = nv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    nv6Var.e = new fc7(e32Var.d.N2, tL_message, false, true);
                                    o10 a = o10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            nv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            nv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(nv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        bm.g3(new dz1(e32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        e32 e32Var2 = this.b;
                        e32Var2.c0();
                        e32Var2.N.invalidate();
                        e32Var2.d.q1(e32Var2, 0);
                        return;
                }
            }
        };
        this.p0 = -1;
        this.r0 = new Runnable(this) { // from class: v22
            public final /* synthetic */ e32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b3) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.g3.O(true);
                        if (!canScrollVertically) {
                            zaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.f3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        e32 e32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    nv6 nv6Var = new nv6();
                                    query.getInt(0);
                                    nv6Var.a = query.getString(1);
                                    nv6Var.b = query.getString(2);
                                    nv6Var.d = query.getString(3);
                                    nv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(nv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = znc.h(e32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = nv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = uf4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = nv6Var.c;
                                    tL_documentAttributeAudio.title = nv6Var.b;
                                    tL_documentAttributeAudio.performer = nv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    nv6Var.e = new fc7(e32Var.d.N2, tL_message, false, true);
                                    o10 a = o10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            nv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            nv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(nv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        bm.g3(new dz1(e32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        e32 e32Var2 = this.b;
                        e32Var2.c0();
                        e32Var2.N.invalidate();
                        e32Var2.d.q1(e32Var2, 0);
                        return;
                }
            }
        };
        this.x0 = -1000000000;
        xw7.f(this.d.N2).b(this, xw7.h2);
        xw7.f(this.d.N2).b(this, xw7.j2);
        xw7.f(this.d.N2).b(this, xw7.i2);
        xw7.f(this.d.N2).b(this, xw7.a4);
        this.S = true;
        Utilities.e.b(new Runnable(this) { // from class: v22
            public final /* synthetic */ e32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.g3.O(true);
                        if (!canScrollVertically) {
                            zaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.f3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        e32 e32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    nv6 nv6Var = new nv6();
                                    query.getInt(0);
                                    nv6Var.a = query.getString(1);
                                    nv6Var.b = query.getString(2);
                                    nv6Var.d = query.getString(3);
                                    nv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(nv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = znc.h(e32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = nv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = uf4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = nv6Var.c;
                                    tL_documentAttributeAudio.title = nv6Var.b;
                                    tL_documentAttributeAudio.performer = nv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    nv6Var.e = new fc7(e32Var.d.N2, tL_message, false, true);
                                    o10 a = o10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            nv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            nv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(nv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        bm.g3(new dz1(e32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        e32 e32Var2 = this.b;
                        e32Var2.c0();
                        e32Var2.N.invalidate();
                        e32Var2.d.q1(e32Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        m22 m22Var = new m22(this.d, k0cVar, context);
        this.L = m22Var;
        s22 s22Var = new s22(context, this.d, new y22(this));
        this.N = s22Var;
        m22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        m22Var.r.addTextChangedListener(new d7(this, (byte) 6));
        m22Var.r.setHint(wi6.M0(2131745330, null));
        frameLayout.addView(s22Var, n6f.g());
        FrameLayout.LayoutParams d = n6f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(m22Var, d);
        rm3 rm3Var = new rm3(context);
        this.O = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        final byte b5 = 4;
        rm3Var.setOnAnimatedHeightChangedListener(new Runnable(this) { // from class: v22
            public final /* synthetic */ e32 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b5) {
                    case 0:
                        za zaVar = this.b.M;
                        int i = -1;
                        boolean canScrollVertically = zaVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < zaVar.getChildCount()) {
                                View childAt = zaVar.getChildAt(i3);
                                int U = RecyclerView.U(childAt);
                                int top = childAt.getTop();
                                if (U >= 0) {
                                    i2 = top;
                                    i = U;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = U;
                                }
                            }
                        }
                        zaVar.g3.O(true);
                        if (!canScrollVertically) {
                            zaVar.f3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.f3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        e32 e32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    nv6 nv6Var = new nv6();
                                    query.getInt(0);
                                    nv6Var.a = query.getString(1);
                                    nv6Var.b = query.getString(2);
                                    nv6Var.d = query.getString(3);
                                    nv6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(nv6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = znc.h(e32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = nv6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = uf4.F(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = nv6Var.c;
                                    tL_documentAttributeAudio.title = nv6Var.b;
                                    tL_documentAttributeAudio.performer = nv6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    nv6Var.e = new fc7(e32Var.d.N2, tL_message, false, true);
                                    o10 a = o10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            nv6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            nv6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(nv6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                        }
                        bm.g3(new dz1(e32Var, arrayList, (byte) 8));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        e32 e32Var2 = this.b;
                        e32Var2.c0();
                        e32Var2.N.invalidate();
                        e32Var2.d.q1(e32Var2, 0);
                        return;
                }
            }
        });
        if (u22Var.k1 != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            rm3Var.addView(frameLayout2);
            rm3Var.j(frameLayout2, true, false);
            FragmentContextView a32Var = new a32(this, context, u22Var.k1, frameLayout, k0cVar, frameLayout2);
            viewGroup = frameLayout;
            frameLayout2.addView(a32Var);
            rm3Var.setCallFragmentContextView(a32Var);
        } else {
            viewGroup = frameLayout;
        }
        FrameLayout.LayoutParams d2 = n6f.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = nu9.w(27.0f, this.d.T.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        viewGroup.addView(rm3Var, d2);
        za zaVar = new za(this, context, u22Var.N2, new c(this, (byte) 27), new y22(this), new y22(this), k0cVar);
        this.M = zaVar;
        zaVar.g3.r = false;
        zaVar.z1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        r1c.l(zaVar, 21, p0c.u5, k0cVar);
        zaVar.setOnScrollListener(new y(this, (byte) 17));
        addView(viewGroup, n6f.e(-1, xw7.d3, 51));
        zaVar.g3.O(false);
        c0();
        int i = this.d.N2;
        this.V = new kk7(i, znc.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        u22 u22Var = this.d;
        if (u22Var.H1 == this || u22Var.I1 == this) {
            u22Var.J = z;
        }
    }

    @Override // i22
    public final void C() {
        this.U.clear();
    }

    @Override // i22
    public final void D() {
        if (this.d0 != null && MediaController.y().H(this.d0)) {
            MediaController.y().l(true, true, false, false);
        }
        this.d0 = null;
    }

    @Override // i22
    public final void N(int i, int i2) {
        this.i0 = i2;
        c0();
    }

    @Override // i22
    public final void T(i22 i22Var) {
        e0();
        this.V.b();
        za zaVar = this.M;
        zaVar.f3.g1(0, 0);
        zaVar.g3.O(false);
    }

    @Override // i22
    public final void V() {
        this.M.E0(0);
    }

    @Override // i22
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.U;
        if (hashSet.size() == 0 || this.c0 == null || this.R) {
            return false;
        }
        this.R = true;
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((nv6) it.next()).e);
        }
        u22 u22Var = this.d;
        return dk.Y(u22Var.N2, u22Var.j0(), u22Var.e0() + arrayList.size(), new cqc() { // from class: z22
            @Override // cqc
            public final void a(Object obj) {
                e32 e32Var = e32.this;
                b32 b32Var = e32Var.c0;
                u22 u22Var2 = e32Var.d;
                b32Var.f(arrayList, u22Var2.i0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                u22Var2.V(true);
            }
        }, 0L);
    }

    @Override // i22
    public final boolean Z() {
        return false;
    }

    public final void c0() {
        int i;
        u22 u22Var = this.d;
        if (u22Var.y2.J() > bm.M(20.0f)) {
            i = bm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = u22Var.l();
            int i2 = this.i0;
            i = l ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            setAllowNestedScrollIfShown(true);
        }
        this.M.setPadding(0, (int) (this.O.c(0.0f) + bm.M(56.0f) + i + u22Var.T.c), 0, this.f);
    }

    public final void d0(ykc ykcVar, View view) {
        if (ykcVar != null) {
            int i = ykcVar.d;
            if (i == this.g0) {
                this.V.b();
                return;
            } else if (i == this.e0) {
                e0();
                return;
            } else if (i == this.f0) {
                f0();
                return;
            }
        }
        if (view instanceof fqa) {
            fqa fqaVar = (fqa) view;
            nv6 nv6Var = (nv6) fqaVar.getTag();
            u22 u22Var = this.d;
            u22Var.getClass();
            int i2 = 1;
            if (u22Var.I0) {
                this.R = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(nv6Var.e);
                this.c0.f(arrayList, u22Var.i0().getText(), false, 0, 0, 0L, false, 0L);
            } else {
                HashSet hashSet = this.U;
                if (hashSet.contains(nv6Var)) {
                    hashSet.remove(nv6Var);
                    ykcVar.e = false;
                    fqaVar.e(false, true);
                    i2 = 2;
                } else {
                    if (this.Q >= 0) {
                        int size = hashSet.size();
                        int i3 = this.Q;
                        if (size >= i3) {
                            String a0 = wi6.a0(null, null, 2131747044, wi6.G(i3, "Files", new Object[0]));
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                            String M0 = wi6.M0(R.string.AppName, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = a0;
                            o40.v(null, 2131747424, alertDialog$Builder, null);
                            return;
                        }
                    }
                    ykcVar.e = true;
                    hashSet.add(nv6Var);
                    fqaVar.e(true, true);
                }
            }
            u22Var.m1(i2);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.i2;
        int i4 = xw7.j2;
        za zaVar = this.M;
        int i5 = xw7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == xw7.a4 && objArr[0] == this.V && zaVar != null) {
                zaVar.g3.O(true);
                return;
            }
            return;
        }
        if (i == i5 || i == i3) {
            int childCount = zaVar.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = zaVar.getChildAt(i6);
                if (childAt instanceof fqa) {
                    fqa fqaVar = (fqa) childAt;
                    if (fqaVar.getMessage() != null) {
                        fqaVar.g(false, true);
                    }
                }
            }
            return;
        }
        if (i == i4 && ((fc7) objArr[0]).T == 0) {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof fqa) {
                    fqa fqaVar2 = (fqa) childAt2;
                    if (fqaVar2.getMessage() != null) {
                        fqaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void e0() {
        bm.r(this.m0);
        String str = this.P;
        byte b = 0;
        if (str != null && str.length() > 0 && this.P.length() < 3) {
            if (this.l0) {
                this.l0 = false;
                g0();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.k0, this.P);
        ArrayList arrayList = this.a0;
        if (!equals) {
            arrayList.clear();
            this.n0 = 0;
            this.o0 = false;
        }
        if (!arrayList.isEmpty() && !this.o0) {
            if (this.l0) {
                this.l0 = false;
                g0();
                return;
            }
            return;
        }
        int i = this.d.N2;
        pk7 u1 = pk7.u1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.j0;
        byte b2 = 1;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.j0 = -1;
        }
        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal = new TLMethod_messages_searchGlobal();
        tLMethod_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.P;
        this.k0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        tLMethod_messages_searchGlobal.q = str2;
        tLMethod_messages_searchGlobal.limit = arrayList.isEmpty() ? 3 : 15;
        if (arrayList.size() > 0) {
            fc7 fc7Var = ((nv6) o40.h(1, arrayList)).e;
            tLMethod_messages_searchGlobal.offset_id = fc7Var.i1();
            tLMethod_messages_searchGlobal.offset_rate = this.n0;
            tLMethod_messages_searchGlobal.offset_peer = u1.l1(fc7.F1(fc7Var.k.peer_id));
        } else {
            tLMethod_messages_searchGlobal.offset_rate = 0;
            tLMethod_messages_searchGlobal.offset_id = 0;
            tLMethod_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.j0 = connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new tc(b), new x22(this, u1, i, b2));
        g0();
    }

    public final void f0() {
        String str;
        bm.r(this.r0);
        byte b = 0;
        if (TextUtils.isEmpty(this.P) || this.P.length() < 3) {
            if (this.y0) {
                this.y0 = false;
                g0();
                return;
            }
            return;
        }
        if (!TextUtils.equals(this.q0, this.P)) {
            this.b0.clear();
            this.s0 = false;
        }
        int i = this.d.N2;
        pk7 u1 = pk7.u1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.p0;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.p0 = -1;
        }
        String str2 = u1.n4.X.f;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        TLRPC.User user = this.t0;
        if (user == null) {
            TLObject e2 = u1.e2(str2);
            user = e2 instanceof TLRPC.User ? (TLRPC.User) e2 : null;
            this.t0 = user;
        }
        if (user == null) {
            if (this.u0 || this.v0) {
                return;
            }
            this.u0 = true;
            u1.c2().a(str2, null, new nx1(this, u1, (byte) 5));
            return;
        }
        TLRPC.User f = znc.h(i).f();
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.bot = u1.s1(this.t0);
        tLMethod_messages_getInlineBotResults.peer = pk7.p1(f);
        if (this.b0.isEmpty() || (str = this.w0) == null) {
            str = "";
        }
        tLMethod_messages_getInlineBotResults.offset = str;
        String str3 = this.P;
        String str4 = str3 != null ? str3 : "";
        this.q0 = str4;
        tLMethod_messages_getInlineBotResults.query = str4;
        this.p0 = connectionsManager.sendRequestTyped(tLMethod_messages_getInlineBotResults, new tc(b), new x22(this, u1, i, b));
        g0();
    }

    public final void g0() {
        v22 v22Var = this.h0;
        bm.r(v22Var);
        bm.g3(v22Var);
    }

    @Override // i22
    public int getCurrentItemTop() {
        za zaVar = this.M;
        if (zaVar.getChildCount() > 0) {
            boolean z = false;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < zaVar.getChildCount(); i2++) {
                View childAt = zaVar.getChildAt(i2);
                int U = RecyclerView.U(childAt);
                if (U == 0) {
                    z = true;
                }
                if (U >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            if (i != Integer.MAX_VALUE) {
                int M = (((i - bm.M(56.0f)) - ((int) this.O.c(0.0f))) - this.d.T.c) - bm.M(8.0f);
                int i3 = (M <= 0 || !z) ? 0 : M;
                mn0 mn0Var = this.J;
                if (M < 0 || !z) {
                    mn0Var.a(true, true);
                    M = i3;
                } else {
                    mn0Var.a(false, true);
                }
                this.K.setTranslationY(M);
                return bm.M(12.0f) + M;
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // i22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // i22
    public int getListTopPadding() {
        return (this.M.getPaddingTop() - bm.M(56.0f)) - ((int) this.O.c(0.0f));
    }

    public ArrayList<fc7> getSelected() {
        ArrayList<fc7> arrayList = new ArrayList<>();
        Iterator it = this.U.iterator();
        while (it.hasNext()) {
            arrayList.add(((nv6) it.next()).e);
        }
        return arrayList;
    }

    @Override // i22
    public int getSelectedItemsCount() {
        return this.U.size();
    }

    @Override // i22
    public ArrayList<t1c> getThemeDescriptions() {
        ArrayList<t1c> arrayList = new ArrayList<>();
        int i = p0c.u5;
        za zaVar = this.M;
        arrayList.add(new t1c(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(zaVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.c6));
        arrayList.add(new t1c(zaVar, 0, new Class[]{View.class}, p0c.h0, (Drawable[]) null, (s1c) null, p0c.X6));
        arrayList.add(new t1c(zaVar, TLObject.FLAG_13, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.c7));
        arrayList.add(new t1c(zaVar, TLObject.FLAG_14, new Class[]{fqa.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, p0c.e7));
        arrayList.add(new t1c(zaVar, 4, new Class[]{fqa.class}, p0c.Z2, (Drawable[]) null, (s1c) null, p0c.A6));
        arrayList.add(new t1c(zaVar, 4, new Class[]{fqa.class}, p0c.a3, (Drawable[]) null, (s1c) null, p0c.t6));
        return arrayList;
    }

    @Override // i22
    public final boolean s() {
        return this.L.h();
    }

    public void setDelegate(b32 b32Var) {
        this.c0 = b32Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.Q = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(sm0 sm0Var) {
        k0c k0cVar = this.c;
        m22 m22Var = this.L;
        if (m22Var != null) {
            m22Var.setupBlurredBackground(sm0Var.c(m22Var, v7e.o(k0cVar), false));
        }
        rm3 rm3Var = this.O;
        if (rm3Var != null) {
            qm0 c = sm0Var.c(rm3Var, v7e.o(k0cVar), false);
            c.s(bm.M(24.0f));
            c.r(bm.M(7.0f));
            rm3Var.setBlurredBackground(c);
        }
    }

    @Override // i22
    public final void w() {
        D();
        u22 u22Var = this.d;
        xw7.f(u22Var.N2).n(this, xw7.h2);
        int i = u22Var.N2;
        xw7.f(i).n(this, xw7.j2);
        xw7.f(i).n(this, xw7.i2);
        xw7.f(i).n(this, xw7.a4);
    }

    @Override // i22
    public final boolean x() {
        if (this.d0 != null && MediaController.y().H(this.d0)) {
            MediaController.y().l(true, true, false, false);
        }
        return false;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            this.N.setFadeAlpha(f);
        }
    }

    @Override // i22
    public final void u() {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}

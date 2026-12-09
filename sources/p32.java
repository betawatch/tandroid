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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p32 extends t22 implements zu7, ab4 {
    public final nn0 J;
    public final FrameLayout K;
    public final x22 L;
    public final za M;
    public final d32 N;
    public final em3 O;
    public String P;
    public int Q;
    public boolean R;
    public boolean S;
    public ArrayList T;
    public final HashSet U;
    public final si7 V;
    public final ArrayList W;
    public final ArrayList a0;
    public final ArrayList b0;
    public m32 c0;
    public pa7 d0;
    public final boolean e0;
    public final byte f0;
    public final byte g0;
    public final g32 h0;
    public int i0;
    public int j0;
    public String k0;
    public boolean l0;
    public final g32 m0;
    public int n0;
    public boolean o0;
    public int p0;
    public String q0;
    public final g32 r0;
    public boolean s0;
    public TLRPC.User t0;
    public boolean u0;
    public boolean v0;
    public String w0;
    public int x0;
    public boolean y0;

    /* JADX WARN: Type inference failed for: r0v7, types: [g32] */
    /* JADX WARN: Type inference failed for: r3v1, types: [g32] */
    /* JADX WARN: Type inference failed for: r3v2, types: [g32] */
    public p32(f32 f32Var, iwb iwbVar, Context context) {
        super(f32Var, iwbVar, context);
        ViewGroup viewGroup;
        this.J = new nn0(0, this, t63.h, 380L, false);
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
        this.h0 = new Runnable(this) { // from class: g32
            public final /* synthetic */ p32 b;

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
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        p32 p32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    yt6 yt6Var = new yt6();
                                    query.getInt(0);
                                    yt6Var.a = query.getString(1);
                                    yt6Var.b = query.getString(2);
                                    yt6Var.d = query.getString(3);
                                    yt6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(yt6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = njc.h(p32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = yt6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = hf4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = yt6Var.c;
                                    tL_documentAttributeAudio.title = yt6Var.b;
                                    tL_documentAttributeAudio.performer = yt6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    yt6Var.e = new pa7(p32Var.d.N2, tL_message, false, true);
                                    p10 a = p10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            yt6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            yt6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(yt6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        bm.f3(new kz1(p32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        p32 p32Var2 = this.b;
                        p32Var2.c0();
                        p32Var2.N.invalidate();
                        p32Var2.d.q1(p32Var2, 0);
                        return;
                }
            }
        };
        this.j0 = -1;
        this.m0 = new Runnable(this) { // from class: g32
            public final /* synthetic */ p32 b;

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
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        p32 p32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    yt6 yt6Var = new yt6();
                                    query.getInt(0);
                                    yt6Var.a = query.getString(1);
                                    yt6Var.b = query.getString(2);
                                    yt6Var.d = query.getString(3);
                                    yt6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(yt6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = njc.h(p32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = yt6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = hf4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = yt6Var.c;
                                    tL_documentAttributeAudio.title = yt6Var.b;
                                    tL_documentAttributeAudio.performer = yt6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    yt6Var.e = new pa7(p32Var.d.N2, tL_message, false, true);
                                    p10 a = p10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            yt6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            yt6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(yt6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        bm.f3(new kz1(p32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        p32 p32Var2 = this.b;
                        p32Var2.c0();
                        p32Var2.N.invalidate();
                        p32Var2.d.q1(p32Var2, 0);
                        return;
                }
            }
        };
        this.p0 = -1;
        this.r0 = new Runnable(this) { // from class: g32
            public final /* synthetic */ p32 b;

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
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        p32 p32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    yt6 yt6Var = new yt6();
                                    query.getInt(0);
                                    yt6Var.a = query.getString(1);
                                    yt6Var.b = query.getString(2);
                                    yt6Var.d = query.getString(3);
                                    yt6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(yt6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = njc.h(p32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = yt6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = hf4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = yt6Var.c;
                                    tL_documentAttributeAudio.title = yt6Var.b;
                                    tL_documentAttributeAudio.performer = yt6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    yt6Var.e = new pa7(p32Var.d.N2, tL_message, false, true);
                                    p10 a = p10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            yt6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            yt6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(yt6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        bm.f3(new kz1(p32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        p32 p32Var2 = this.b;
                        p32Var2.c0();
                        p32Var2.N.invalidate();
                        p32Var2.d.q1(p32Var2, 0);
                        return;
                }
            }
        };
        this.x0 = -1000000000;
        dv7.f(this.d.N2).b(this, dv7.h2);
        dv7.f(this.d.N2).b(this, dv7.j2);
        dv7.f(this.d.N2).b(this, dv7.i2);
        dv7.f(this.d.N2).b(this, dv7.X3);
        this.S = true;
        Utilities.e.b(new Runnable(this) { // from class: g32
            public final /* synthetic */ p32 b;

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
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        p32 p32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    yt6 yt6Var = new yt6();
                                    query.getInt(0);
                                    yt6Var.a = query.getString(1);
                                    yt6Var.b = query.getString(2);
                                    yt6Var.d = query.getString(3);
                                    yt6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(yt6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = njc.h(p32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = yt6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = hf4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = yt6Var.c;
                                    tL_documentAttributeAudio.title = yt6Var.b;
                                    tL_documentAttributeAudio.performer = yt6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    yt6Var.e = new pa7(p32Var.d.N2, tL_message, false, true);
                                    p10 a = p10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            yt6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            yt6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(yt6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        bm.f3(new kz1(p32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        p32 p32Var2 = this.b;
                        p32Var2.c0();
                        p32Var2.N.invalidate();
                        p32Var2.d.q1(p32Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.K = frameLayout;
        x22 x22Var = new x22(this.d, iwbVar, context);
        this.L = x22Var;
        d32 d32Var = new d32(context, this.d, new j32(this));
        this.N = d32Var;
        x22Var.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        x22Var.r.addTextChangedListener(new d7(this, (byte) 7));
        x22Var.r.setHint(kh6.M0(2131745404, null));
        frameLayout.addView(d32Var, k1f.g());
        FrameLayout.LayoutParams d = k1f.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.T.c;
        frameLayout.addView(x22Var, d);
        em3 em3Var = new em3(context);
        this.O = em3Var;
        em3Var.setPadding(bm.M(11.0f), bm.M(21.0f), bm.M(11.0f), bm.M(21.0f));
        final byte b5 = 4;
        em3Var.setOnAnimatedHeightChangedListener(new Runnable(this) { // from class: g32
            public final /* synthetic */ p32 b;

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
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        zaVar.h3.O(true);
                        if (!canScrollVertically) {
                            zaVar.g3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.g3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        p32 p32Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    yt6 yt6Var = new yt6();
                                    query.getInt(0);
                                    yt6Var.a = query.getString(1);
                                    yt6Var.b = query.getString(2);
                                    yt6Var.d = query.getString(3);
                                    yt6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(yt6Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = njc.h(p32Var.d.N2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = yt6Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String E = hf4.E(file);
                                    TLRPC.Document document = tL_message.media.document;
                                    document.id = 0L;
                                    document.access_hash = 0L;
                                    document.file_reference = new byte[0];
                                    document.date = tL_message.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (E.length() <= 0) {
                                        E = "mp3";
                                    }
                                    sb.append(E);
                                    document.mime_type = sb.toString();
                                    tL_message.media.document.size = (int) file.length();
                                    tL_message.media.document.dc_id = 0;
                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                    tL_documentAttributeAudio.duration = yt6Var.c;
                                    tL_documentAttributeAudio.title = yt6Var.b;
                                    tL_documentAttributeAudio.performer = yt6Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    yt6Var.e = new pa7(p32Var.d.N2, tL_message, false, true);
                                    p10 a = p10.a(file);
                                    if (a != null && a.o != null) {
                                        int M = bm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            yt6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            yt6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(yt6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                        }
                        bm.f3(new kz1(p32Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.f0();
                        return;
                    default:
                        p32 p32Var2 = this.b;
                        p32Var2.c0();
                        p32Var2.N.invalidate();
                        p32Var2.d.q1(p32Var2, 0);
                        return;
                }
            }
        });
        if (f32Var.k1 != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            em3Var.addView(frameLayout2);
            em3Var.j(frameLayout2, true, false);
            FragmentContextView l32Var = new l32(this, context, f32Var.k1, frameLayout, iwbVar, frameLayout2);
            viewGroup = frameLayout;
            frameLayout2.addView(l32Var);
            em3Var.setCallFragmentContextView(l32Var);
        } else {
            viewGroup = frameLayout;
        }
        FrameLayout.LayoutParams d2 = k1f.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = op9.w(27.0f, this.d.T.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        viewGroup.addView(em3Var, d2);
        za zaVar = new za(this, context, f32Var.N2, new c(this, (byte) 27), new j32(this), new j32(this), iwbVar);
        this.M = zaVar;
        zaVar.h3.r = false;
        zaVar.y1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        lxb.l(zaVar, 21, nwb.A5, iwbVar);
        zaVar.setOnScrollListener(new y(this, (byte) 17));
        addView(viewGroup, k1f.e(-1, dv7.d3, 51));
        zaVar.h3.O(false);
        c0();
        int i = this.d.N2;
        this.V = new si7(i, njc.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        f32 f32Var = this.d;
        if (f32Var.H1 == this || f32Var.I1 == this) {
            f32Var.J = z;
        }
    }

    @Override // t22
    public final void B() {
        this.U.clear();
    }

    @Override // t22
    public final void C() {
        if (this.d0 != null && MediaController.z().H(this.d0)) {
            MediaController.z().l(true, true);
        }
        this.d0 = null;
    }

    @Override // t22
    public final void N(int i, int i2) {
        this.i0 = i2;
        c0();
    }

    @Override // t22
    public final void T(t22 t22Var) {
        e0();
        this.V.b();
        za zaVar = this.M;
        zaVar.g3.g1(0, 0);
        zaVar.h3.O(false);
    }

    @Override // t22
    public final void V() {
        this.M.C0(0);
    }

    @Override // t22
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.U;
        if (hashSet.size() == 0 || this.c0 == null || this.R) {
            return false;
        }
        this.R = true;
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((yt6) it.next()).e);
        }
        f32 f32Var = this.d;
        return dk.Y(f32Var.N2, f32Var.k0(), f32Var.f0() + arrayList.size(), new glc() { // from class: k32
            @Override // glc
            public final void a(Object obj) {
                p32 p32Var = p32.this;
                m32 m32Var = p32Var.c0;
                f32 f32Var2 = p32Var.d;
                m32Var.f(arrayList, f32Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                f32Var2.W(true);
            }
        }, 0L);
    }

    @Override // t22
    public final boolean Z() {
        return false;
    }

    public final void c0() {
        int i;
        f32 f32Var = this.d;
        if (f32Var.y2.J() > bm.M(20.0f)) {
            i = bm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = f32Var.l();
            int i2 = this.i0;
            i = l ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            setAllowNestedScrollIfShown(true);
        }
        this.M.setPadding(0, (int) (this.O.c(0.0f) + bm.M(56.0f) + i + f32Var.T.c), 0, this.f);
    }

    public final void d0(sgc sgcVar, View view) {
        if (sgcVar != null) {
            int i = sgcVar.d;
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
        if (view instanceof yma) {
            yma ymaVar = (yma) view;
            yt6 yt6Var = (yt6) ymaVar.getTag();
            f32 f32Var = this.d;
            f32Var.getClass();
            int i2 = 1;
            if (f32Var.I0) {
                this.R = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(yt6Var.e);
                this.c0.f(arrayList, f32Var.j0().getText(), false, 0, 0, 0L, false, 0L);
            } else {
                HashSet hashSet = this.U;
                if (hashSet.contains(yt6Var)) {
                    hashSet.remove(yt6Var);
                    sgcVar.e = false;
                    ymaVar.e(false, true);
                    i2 = 2;
                } else {
                    if (this.Q >= 0) {
                        int size = hashSet.size();
                        int i3 = this.Q;
                        if (size >= i3) {
                            String a0 = kh6.a0(null, null, 2131747117, kh6.G(i3, "Files", new Object[0]));
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                            String M0 = kh6.M0(R.string.AppName, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            deVar.U = a0;
                            k10.u(null, 2131747497, alertDialog$Builder, null);
                            return;
                        }
                    }
                    sgcVar.e = true;
                    hashSet.add(yt6Var);
                    ymaVar.e(true, true);
                }
            }
            f32Var.m1(i2);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.i2;
        int i4 = dv7.j2;
        za zaVar = this.M;
        int i5 = dv7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == dv7.X3 && objArr[0] == this.V && zaVar != null) {
                zaVar.h3.O(true);
                return;
            }
            return;
        }
        if (i == i5 || i == i3) {
            int childCount = zaVar.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = zaVar.getChildAt(i6);
                if (childAt instanceof yma) {
                    yma ymaVar = (yma) childAt;
                    if (ymaVar.getMessage() != null) {
                        ymaVar.g(false, true);
                    }
                }
            }
            return;
        }
        if (i == i4 && ((pa7) objArr[0]).T == 0) {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof yma) {
                    yma ymaVar2 = (yma) childAt2;
                    if (ymaVar2.getMessage() != null) {
                        ymaVar2.g(false, true);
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
        xi7 s1 = xi7.s1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.j0;
        byte b2 = 1;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.j0 = -1;
        }
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.P;
        this.k0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        tL_messages_searchGlobal.q = str2;
        tL_messages_searchGlobal.limit = arrayList.isEmpty() ? 3 : 15;
        if (arrayList.size() > 0) {
            pa7 pa7Var = ((yt6) k10.g(1, arrayList)).e;
            tL_messages_searchGlobal.offset_id = pa7Var.f1();
            tL_messages_searchGlobal.offset_rate = this.n0;
            tL_messages_searchGlobal.offset_peer = s1.j1(pa7.C1(pa7Var.k.peer_id));
        } else {
            tL_messages_searchGlobal.offset_rate = 0;
            tL_messages_searchGlobal.offset_id = 0;
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.j0 = connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new tc(b), new i32(this, s1, i, b2));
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
        xi7 s1 = xi7.s1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.p0;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.p0 = -1;
        }
        String str2 = s1.n4.S.f;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        TLRPC.User user = this.t0;
        if (user == null) {
            TLObject c2 = s1.c2(str2);
            user = c2 instanceof TLRPC.User ? (TLRPC.User) c2 : null;
            this.t0 = user;
        }
        if (user == null) {
            if (this.u0 || this.v0) {
                return;
            }
            this.u0 = true;
            s1.a2().a(str2, null, new xx1((Object) this, (Object) s1, (byte) 5));
            return;
        }
        TLRPC.User f = njc.h(i).f();
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.bot = s1.q1(this.t0);
        tL_messages_getInlineBotResults.peer = xi7.n1(f);
        if (this.b0.isEmpty() || (str = this.w0) == null) {
            str = "";
        }
        tL_messages_getInlineBotResults.offset = str;
        String str3 = this.P;
        String str4 = str3 != null ? str3 : "";
        this.q0 = str4;
        tL_messages_getInlineBotResults.query = str4;
        this.p0 = connectionsManager.sendRequestTyped(tL_messages_getInlineBotResults, new tc(b), new i32(this, s1, i, b));
        g0();
    }

    public final void g0() {
        g32 g32Var = this.h0;
        bm.r(g32Var);
        bm.f3(g32Var);
    }

    @Override // t22
    public int getCurrentItemTop() {
        za zaVar = this.M;
        if (zaVar.getChildCount() > 0) {
            boolean z = false;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < zaVar.getChildCount(); i2++) {
                View childAt = zaVar.getChildAt(i2);
                int S = RecyclerView.S(childAt);
                if (S == 0) {
                    z = true;
                }
                if (S >= 0 && childAt.getTop() < i) {
                    i = childAt.getTop();
                }
            }
            if (i != Integer.MAX_VALUE) {
                int M = (((i - bm.M(56.0f)) - ((int) this.O.c(0.0f))) - this.d.T.c) - bm.M(8.0f);
                int i3 = (M <= 0 || !z) ? 0 : M;
                nn0 nn0Var = this.J;
                if (M < 0 || !z) {
                    nn0Var.a(true, true);
                    M = i3;
                } else {
                    nn0Var.a(false, true);
                }
                this.K.setTranslationY(M);
                return bm.M(12.0f) + M;
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // t22
    public int getFirstOffset() {
        return bm.M(4.0f) + getListTopPadding();
    }

    @Override // t22
    public int getListTopPadding() {
        return (this.M.getPaddingTop() - bm.M(56.0f)) - ((int) this.O.c(0.0f));
    }

    public ArrayList<pa7> getSelected() {
        ArrayList<pa7> arrayList = new ArrayList<>();
        Iterator it = this.U.iterator();
        while (it.hasNext()) {
            arrayList.add(((yt6) it.next()).e);
        }
        return arrayList;
    }

    @Override // t22
    public int getSelectedItemsCount() {
        return this.U.size();
    }

    @Override // t22
    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        int i = nwb.A5;
        za zaVar = this.M;
        arrayList.add(new nxb(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(zaVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i6));
        arrayList.add(new nxb(zaVar, 0, new Class[]{View.class}, nwb.j0, (Drawable[]) null, (mxb) null, nwb.d7));
        arrayList.add(new nxb(zaVar, TLObject.FLAG_13, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.i7));
        arrayList.add(new nxb(zaVar, TLObject.FLAG_14, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.k7));
        arrayList.add(new nxb(zaVar, 4, new Class[]{yma.class}, nwb.f3, (Drawable[]) null, (mxb) null, nwb.G6));
        arrayList.add(new nxb(zaVar, 4, new Class[]{yma.class}, nwb.g3, (Drawable[]) null, (mxb) null, nwb.z6));
        return arrayList;
    }

    @Override // t22
    public final boolean r() {
        return this.L.h();
    }

    public void setDelegate(m32 m32Var) {
        this.c0 = m32Var;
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
        iwb iwbVar = this.c;
        x22 x22Var = this.L;
        if (x22Var != null) {
            x22Var.setupBlurredBackground(sm0Var.c(x22Var, v2e.n(iwbVar), false));
        }
        em3 em3Var = this.O;
        if (em3Var != null) {
            qm0 c = sm0Var.c(em3Var, v2e.n(iwbVar), false);
            c.s(bm.M(24.0f));
            c.r(bm.M(7.0f));
            em3Var.setBlurredBackground(c);
        }
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            this.N.setFadeAlpha(f);
        }
    }

    @Override // t22
    public final void w() {
        C();
        f32 f32Var = this.d;
        dv7.f(f32Var.N2).n(this, dv7.h2);
        int i = f32Var.N2;
        dv7.f(i).n(this, dv7.j2);
        dv7.f(i).n(this, dv7.i2);
        dv7.f(i).n(this, dv7.X3);
    }

    @Override // t22
    public final boolean x() {
        if (this.d0 == null || !MediaController.z().H(this.d0)) {
            return false;
        }
        MediaController.z().l(true, true);
        return false;
    }

    @Override // t22
    public final void u() {
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}

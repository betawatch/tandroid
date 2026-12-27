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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d52 extends h42 implements a38, ag4 {
    public int A0;
    public boolean B0;
    public final bp0 M;
    public final FrameLayout N;
    public final l42 O;
    public final za P;
    public final r42 Q;
    public final cq3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final fq7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public a52 f0;
    public vh7 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final u42 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final u42 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final u42 u0;
    public boolean v0;
    public TLRPC.User w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    /* JADX WARN: Type inference failed for: r0v7, types: [u42] */
    /* JADX WARN: Type inference failed for: r3v1, types: [u42] */
    /* JADX WARN: Type inference failed for: r3v2, types: [u42] */
    public d52(t42 t42Var, krd krdVar, Context context) {
        super(t42Var, krdVar, context);
        ViewGroup viewGroup;
        this.M = new bp0(0, this, d93.h, 380L, false);
        this.T = -1;
        this.W = new ArrayList();
        this.a0 = new HashSet();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        final byte b = 1;
        this.h0 = true;
        final byte b2 = 2;
        this.i0 = (byte) 2;
        final byte b3 = 3;
        this.j0 = (byte) 3;
        final byte b4 = 0;
        this.k0 = new Runnable(this) { // from class: u42
            public final /* synthetic */ d52 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b4) {
                    case 0:
                        za zaVar = this.b.P;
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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        d52 d52Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    k17 k17Var = new k17();
                                    query.getInt(0);
                                    k17Var.a = query.getString(1);
                                    k17Var.b = query.getString(2);
                                    k17Var.d = query.getString(3);
                                    k17Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(k17Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = mfe.h(d52Var.d.Q2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = k17Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = hk4.F(file);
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
                                    tL_documentAttributeAudio.duration = k17Var.c;
                                    tL_documentAttributeAudio.title = k17Var.b;
                                    tL_documentAttributeAudio.performer = k17Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    k17Var.e = new vh7(d52Var.d.Q2, tL_message, false, true);
                                    w20 a = w20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = an.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            k17Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            k17Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(k17Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        an.h3(new v02(d52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        d52 d52Var2 = this.b;
                        d52Var2.c0();
                        d52Var2.Q.invalidate();
                        d52Var2.d.q1(d52Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) { // from class: u42
            public final /* synthetic */ d52 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        za zaVar = this.b.P;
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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        d52 d52Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    k17 k17Var = new k17();
                                    query.getInt(0);
                                    k17Var.a = query.getString(1);
                                    k17Var.b = query.getString(2);
                                    k17Var.d = query.getString(3);
                                    k17Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(k17Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = mfe.h(d52Var.d.Q2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = k17Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = hk4.F(file);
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
                                    tL_documentAttributeAudio.duration = k17Var.c;
                                    tL_documentAttributeAudio.title = k17Var.b;
                                    tL_documentAttributeAudio.performer = k17Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    k17Var.e = new vh7(d52Var.d.Q2, tL_message, false, true);
                                    w20 a = w20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = an.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            k17Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            k17Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(k17Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        an.h3(new v02(d52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        d52 d52Var2 = this.b;
                        d52Var2.c0();
                        d52Var2.Q.invalidate();
                        d52Var2.d.q1(d52Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) { // from class: u42
            public final /* synthetic */ d52 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b3) {
                    case 0:
                        za zaVar = this.b.P;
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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        d52 d52Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    k17 k17Var = new k17();
                                    query.getInt(0);
                                    k17Var.a = query.getString(1);
                                    k17Var.b = query.getString(2);
                                    k17Var.d = query.getString(3);
                                    k17Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(k17Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = mfe.h(d52Var.d.Q2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = k17Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = hk4.F(file);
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
                                    tL_documentAttributeAudio.duration = k17Var.c;
                                    tL_documentAttributeAudio.title = k17Var.b;
                                    tL_documentAttributeAudio.performer = k17Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    k17Var.e = new vh7(d52Var.d.Q2, tL_message, false, true);
                                    w20 a = w20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = an.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            k17Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            k17Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(k17Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        an.h3(new v02(d52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        d52 d52Var2 = this.b;
                        d52Var2.c0();
                        d52Var2.Q.invalidate();
                        d52Var2.d.q1(d52Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        e38.f(this.d.Q2).b(this, e38.h2);
        e38.f(this.d.Q2).b(this, e38.j2);
        e38.f(this.d.Q2).b(this, e38.i2);
        e38.f(this.d.Q2).b(this, e38.a4);
        this.V = true;
        Utilities.e.b(new Runnable(this) { // from class: u42
            public final /* synthetic */ d52 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        za zaVar = this.b.P;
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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        d52 d52Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    k17 k17Var = new k17();
                                    query.getInt(0);
                                    k17Var.a = query.getString(1);
                                    k17Var.b = query.getString(2);
                                    k17Var.d = query.getString(3);
                                    k17Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(k17Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = mfe.h(d52Var.d.Q2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = k17Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = hk4.F(file);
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
                                    tL_documentAttributeAudio.duration = k17Var.c;
                                    tL_documentAttributeAudio.title = k17Var.b;
                                    tL_documentAttributeAudio.performer = k17Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    k17Var.e = new vh7(d52Var.d.Q2, tL_message, false, true);
                                    w20 a = w20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = an.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            k17Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            k17Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(k17Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        an.h3(new v02(d52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        d52 d52Var2 = this.b;
                        d52Var2.c0();
                        d52Var2.Q.invalidate();
                        d52Var2.d.q1(d52Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        l42 l42Var = new l42(this.d, krdVar, context);
        this.O = l42Var;
        r42 r42Var = new r42(context, this.d, new x42(this));
        this.Q = r42Var;
        l42Var.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        l42Var.r.addTextChangedListener(new d7(this, (byte) 7));
        l42Var.r.setHint(qo6.M0(2131745302, null));
        frameLayout.addView(r42Var, tzg.g());
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(l42Var, d);
        cq3 cq3Var = new cq3(context);
        this.R = cq3Var;
        cq3Var.setPadding(an.M(11.0f), an.M(21.0f), an.M(11.0f), an.M(21.0f));
        final byte b5 = 4;
        cq3Var.setOnAnimatedHeightChangedListener(new Runnable(this) { // from class: u42
            public final /* synthetic */ d52 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (b5) {
                    case 0:
                        za zaVar = this.b.P;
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
                        zaVar.j3.O(true);
                        if (!canScrollVertically) {
                            zaVar.i3.g1(0, 0);
                            return;
                        } else {
                            if (i >= 0) {
                                zaVar.i3.g1(i, i2 - zaVar.getPaddingTop());
                                return;
                            }
                            return;
                        }
                    case 1:
                        d52 d52Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    k17 k17Var = new k17();
                                    query.getInt(0);
                                    k17Var.a = query.getString(1);
                                    k17Var.b = query.getString(2);
                                    k17Var.d = query.getString(3);
                                    k17Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(k17Var.d);
                                    TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                    tL_message.out = true;
                                    tL_message.id = i4;
                                    tL_message.peer_id = new TLRPC.TL_peerUser();
                                    TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                    tL_message.from_id = tL_peerUser;
                                    TLRPC.Peer peer = tL_message.peer_id;
                                    long e = mfe.h(d52Var.d.Q2).e();
                                    tL_peerUser.user_id = e;
                                    peer.user_id = e;
                                    tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                    tL_message.message = "";
                                    tL_message.attachPath = k17Var.d;
                                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                    tL_message.media = tL_messageMediaDocument;
                                    tL_messageMediaDocument.flags |= 3;
                                    tL_messageMediaDocument.document = new TLRPC.TL_document();
                                    tL_message.flags |= 768;
                                    String F = hk4.F(file);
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
                                    tL_documentAttributeAudio.duration = k17Var.c;
                                    tL_documentAttributeAudio.title = k17Var.b;
                                    tL_documentAttributeAudio.performer = k17Var.a;
                                    tL_documentAttributeAudio.flags |= 3;
                                    tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                    TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                    tL_documentAttributeFilename.file_name = file.getName();
                                    tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                    k17Var.e = new vh7(d52Var.d.Q2, tL_message, false, true);
                                    w20 a = w20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = an.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            k17Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            k17Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(k17Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                        }
                        an.h3(new v02(d52Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.f0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        d52 d52Var2 = this.b;
                        d52Var2.c0();
                        d52Var2.Q.invalidate();
                        d52Var2.d.q1(d52Var2, 0);
                        return;
                }
            }
        });
        if (t42Var.n1 != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            cq3Var.addView(frameLayout2);
            cq3Var.j(frameLayout2, true, false);
            FragmentContextView z42Var = new z42(this, context, t42Var.n1, frameLayout, krdVar, frameLayout2);
            viewGroup = frameLayout;
            frameLayout2.addView(z42Var);
            cq3Var.setCallFragmentContextView(z42Var);
        } else {
            viewGroup = frameLayout;
        }
        FrameLayout.LayoutParams d2 = tzg.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = de9.v(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        viewGroup.addView(cq3Var, d2);
        za zaVar = new za(this, context, t42Var.Q2, new d(this, (byte) 27), new x42(this), new x42(this), krdVar);
        this.P = zaVar;
        zaVar.j3.r = false;
        zaVar.z1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        qsd.l(zaVar, 21, ord.u5, krdVar);
        zaVar.setOnScrollListener(new x(this, (byte) 18));
        addView(viewGroup, tzg.e(-1, e38.d3, 51));
        zaVar.j3.O(false);
        c0();
        int i = this.d.Q2;
        this.b0 = new fq7(i, mfe.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        t42 t42Var = this.d;
        if (t42Var.K1 == this || t42Var.L1 == this) {
            t42Var.M = z;
        }
    }

    @Override // h42
    public final void B() {
        this.a0.clear();
    }

    @Override // h42
    public final void C() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().l(true, true, false, false);
        }
        this.g0 = null;
    }

    @Override // h42
    public final void L(int i, int i2) {
        this.l0 = i2;
        c0();
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override // h42
    public final void T(h42 h42Var) {
        f0();
        this.b0.b();
        za zaVar = this.P;
        zaVar.i3.g1(0, 0);
        zaVar.j3.O(false);
    }

    @Override // h42
    public final void V() {
        this.P.E0(0);
    }

    @Override // h42
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.a0;
        if (hashSet.size() == 0 || this.f0 == null || this.U) {
            return false;
        }
        this.U = true;
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((k17) it.next()).e);
        }
        t42 t42Var = this.d;
        return dl.Y(t42Var.Q2, t42Var.k0(), t42Var.f0() + arrayList.size(), new qhe() { // from class: y42
            @Override // qhe
            public final void a(Object obj) {
                d52 d52Var = d52.this;
                a52 a52Var = d52Var.f0;
                t42 t42Var2 = d52Var.d;
                a52Var.d(arrayList, t42Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                t42Var2.V(true);
            }
        }, 0L);
    }

    @Override // h42
    public final boolean Z() {
        return false;
    }

    public final void c0() {
        int i;
        t42 t42Var = this.d;
        if (t42Var.B2.J() > an.M(20.0f)) {
            i = an.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = t42Var.l();
            int i2 = this.l0;
            i = l ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            setAllowNestedScrollIfShown(true);
        }
        this.P.setPadding(0, (int) (this.R.c(0.0f) + an.M(56.0f) + i + t42Var.W.c), 0, this.f);
    }

    public final void d0(lce lceVar, View view) {
        if (lceVar != null) {
            int i = lceVar.d;
            if (i == this.j0) {
                this.b0.b();
                return;
            } else if (i == this.h0) {
                f0();
                return;
            } else if (i == this.i0) {
                g0();
                return;
            }
        }
        if (view instanceof nxa) {
            nxa nxaVar = (nxa) view;
            k17 k17Var = (k17) nxaVar.getTag();
            t42 t42Var = this.d;
            t42Var.getClass();
            int i2 = 1;
            if (t42Var.L0) {
                this.U = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(k17Var.e);
                this.f0.d(arrayList, t42Var.j0().getText(), false, 0, 0, 0L, false, 0L);
            } else {
                HashSet hashSet = this.a0;
                if (hashSet.contains(k17Var)) {
                    hashSet.remove(k17Var);
                    lceVar.e = false;
                    nxaVar.e(false, true);
                    i2 = 2;
                } else {
                    if (this.T >= 0) {
                        int size = hashSet.size();
                        int i3 = this.T;
                        if (size >= i3) {
                            String a0 = qo6.a0(null, null, 2131747016, qo6.G(i3, "Files", new Object[0]));
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                            String M0 = qo6.M0(R.string.AppName, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            dfVar.X = a0;
                            w50.v(null, 2131747396, alertDialog$Builder, null);
                            return;
                        }
                    }
                    lceVar.e = true;
                    hashSet.add(k17Var);
                    nxaVar.e(true, true);
                }
            }
            t42Var.m1(i2);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.i2;
        int i4 = e38.j2;
        za zaVar = this.P;
        int i5 = e38.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == e38.a4 && objArr[0] == this.b0 && zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == i5 || i == i3) {
            int childCount = zaVar.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = zaVar.getChildAt(i6);
                if (childAt instanceof nxa) {
                    nxa nxaVar = (nxa) childAt;
                    if (nxaVar.getMessage() != null) {
                        nxaVar.g(false, true);
                    }
                }
            }
            return;
        }
        if (i == i4 && ((vh7) objArr[0]).T == 0) {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof nxa) {
                    nxa nxaVar2 = (nxa) childAt2;
                    if (nxaVar2.getMessage() != null) {
                        nxaVar2.g(false, true);
                    }
                }
            }
        }
    }

    public final void f0() {
        an.r(this.p0);
        String str = this.S;
        byte b = 0;
        if (str != null && str.length() > 0 && this.S.length() < 3) {
            if (this.o0) {
                this.o0 = false;
                h0();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.n0, this.S);
        ArrayList arrayList = this.d0;
        if (!equals) {
            arrayList.clear();
            this.q0 = 0;
            this.r0 = false;
        }
        if (!arrayList.isEmpty() && !this.r0) {
            if (this.o0) {
                this.o0 = false;
                h0();
                return;
            }
            return;
        }
        int i = this.d.Q2;
        kq7 w1 = kq7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.m0;
        byte b2 = 1;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.m0 = -1;
        }
        sad sadVar = new sad();
        sadVar.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        sadVar.q = str2;
        sadVar.limit = arrayList.isEmpty() ? 3 : 15;
        if (arrayList.size() > 0) {
            vh7 vh7Var = ((k17) w50.g(1, arrayList)).e;
            sadVar.offset_id = vh7Var.i1();
            sadVar.offset_rate = this.q0;
            sadVar.offset_peer = w1.n1(vh7.F1(vh7Var.k.peer_id));
        } else {
            sadVar.offset_rate = 0;
            sadVar.offset_id = 0;
            sadVar.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.m0 = connectionsManager.sendRequestTyped(sadVar, new oc(b), new w42(this, w1, i, b2));
        h0();
    }

    public final void g0() {
        String str;
        an.r(this.u0);
        byte b = 0;
        if (TextUtils.isEmpty(this.S) || this.S.length() < 3) {
            if (this.B0) {
                this.B0 = false;
                h0();
                return;
            }
            return;
        }
        if (!TextUtils.equals(this.t0, this.S)) {
            this.e0.clear();
            this.v0 = false;
        }
        int i = this.d.Q2;
        kq7 w1 = kq7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.s0;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.s0 = -1;
        }
        String str2 = w1.r4.X.f;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        TLRPC.User user = this.w0;
        if (user == null) {
            TLObject g2 = w1.g2(str2);
            user = g2 instanceof TLRPC.User ? (TLRPC.User) g2 : null;
            this.w0 = user;
        }
        if (user == null) {
            if (this.x0 || this.y0) {
                return;
            }
            this.x0 = true;
            w1.e2().a(str2, null, new pw1(this, w1, (byte) 6));
            return;
        }
        TLRPC.User f = mfe.h(i).f();
        v6d v6dVar = new v6d();
        v6dVar.bot = w1.u1(this.w0);
        v6dVar.peer = kq7.r1(f);
        if (this.e0.isEmpty() || (str = this.z0) == null) {
            str = "";
        }
        v6dVar.offset = str;
        String str3 = this.S;
        String str4 = str3 != null ? str3 : "";
        this.t0 = str4;
        v6dVar.query = str4;
        this.s0 = connectionsManager.sendRequestTyped(v6dVar, new oc(b), new w42(this, w1, i, b));
        h0();
    }

    @Override // h42
    public int getCurrentItemTop() {
        za zaVar = this.P;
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
                int M = (((i - an.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - an.M(8.0f);
                int i3 = (M <= 0 || !z) ? 0 : M;
                bp0 bp0Var = this.M;
                if (M < 0 || !z) {
                    bp0Var.a(true, true);
                    M = i3;
                } else {
                    bp0Var.a(false, true);
                }
                this.N.setTranslationY(M);
                return an.M(12.0f) + M;
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // h42
    public int getFirstOffset() {
        return an.M(4.0f) + getListTopPadding();
    }

    @Override // h42
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - an.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<vh7> getSelected() {
        ArrayList<vh7> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((k17) it.next()).e);
        }
        return arrayList;
    }

    @Override // h42
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override // h42
    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        int i = ord.u5;
        za zaVar = this.P;
        arrayList.add(new ssd(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(zaVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.c6));
        arrayList.add(new ssd(zaVar, 0, new Class[]{View.class}, ord.h0, (Drawable[]) null, (rsd) null, ord.X6));
        arrayList.add(new ssd(zaVar, TLObject.FLAG_13, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.c7));
        arrayList.add(new ssd(zaVar, TLObject.FLAG_14, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.e7));
        arrayList.add(new ssd(zaVar, 4, new Class[]{nxa.class}, ord.Z2, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(zaVar, 4, new Class[]{nxa.class}, ord.a3, (Drawable[]) null, (rsd) null, ord.t6));
        return arrayList;
    }

    public final void h0() {
        u42 u42Var = this.k0;
        an.r(u42Var);
        an.h3(u42Var);
    }

    @Override // h42
    public final boolean s() {
        return this.O.h();
    }

    public void setDelegate(a52 a52Var) {
        this.f0 = a52Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(go0 go0Var) {
        krd krdVar = this.c;
        l42 l42Var = this.O;
        if (l42Var != null) {
            l42Var.setupBlurredBackground(go0Var.c(l42Var, r1g.o(krdVar), false));
        }
        cq3 cq3Var = this.R;
        if (cq3Var != null) {
            eo0 c = go0Var.c(cq3Var, r1g.o(krdVar), false);
            c.s(an.M(24.0f));
            c.r(an.M(7.0f));
            cq3Var.setBlurredBackground(c);
        }
    }

    @Override // h42
    public final void w() {
        C();
        t42 t42Var = this.d;
        e38.f(t42Var.Q2).n(this, e38.h2);
        int i = t42Var.Q2;
        e38.f(i).n(this, e38.j2);
        e38.f(i).n(this, e38.i2);
        e38.f(i).n(this, e38.a4);
    }

    @Override // h42
    public final boolean x() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().l(true, true, false, false);
        }
        return false;
    }

    @Override // h42
    public final void u() {
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}

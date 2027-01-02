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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p12 extends t02 implements fq7, s84 {
    public int A0;
    public boolean B0;
    public final wn0 M;
    public final FrameLayout N;
    public final x02 O;
    public final za P;
    public final d12 Q;
    public final gk3 R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public ArrayList W;
    public final HashSet a0;
    public final md7 b0;
    public final ArrayList c0;
    public final ArrayList d0;
    public final ArrayList e0;
    public m12 f0;
    public n57 g0;
    public final boolean h0;
    public final byte i0;
    public final byte j0;
    public final g12 k0;
    public int l0;
    public int m0;
    public String n0;
    public boolean o0;
    public final g12 p0;
    public int q0;
    public boolean r0;
    public int s0;
    public String t0;
    public final g12 u0;
    public boolean v0;
    public w8d w0;
    public boolean x0;
    public boolean y0;
    public String z0;

    /* JADX WARN: Type inference failed for: r0v7, types: [g12] */
    /* JADX WARN: Type inference failed for: r3v1, types: [g12] */
    /* JADX WARN: Type inference failed for: r3v2, types: [g12] */
    public p12(f12 f12Var, ave aveVar, Context context) {
        super(f12Var, aveVar, context);
        ViewGroup viewGroup;
        this.M = new wn0(0, this, q33.h, 380L, false);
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
        this.k0 = new Runnable(this) { // from class: g12
            public final /* synthetic */ p12 b;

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
                        p12 p12Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    np6 np6Var = new np6();
                                    query.getInt(0);
                                    np6Var.a = query.getString(1);
                                    np6Var.b = query.getString(2);
                                    np6Var.d = query.getString(3);
                                    np6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(np6Var.d);
                                    lgc lgcVar = new lgc();
                                    lgcVar.out = true;
                                    lgcVar.id = i4;
                                    lgcVar.peer_id = new umc();
                                    umc umcVar = new umc();
                                    lgcVar.from_id = umcVar;
                                    ylc ylcVar = lgcVar.peer_id;
                                    long e = yhf.h(p12Var.d.Q2).e();
                                    umcVar.user_id = e;
                                    ylcVar.user_id = e;
                                    lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                                    lgcVar.message = "";
                                    lgcVar.attachPath = np6Var.d;
                                    kec kecVar = new kec();
                                    lgcVar.media = kecVar;
                                    kecVar.flags |= 3;
                                    kecVar.document = new rsb();
                                    lgcVar.flags |= 768;
                                    String F = sc4.F(file);
                                    dsb dsbVar = lgcVar.media.document;
                                    dsbVar.id = 0L;
                                    dsbVar.access_hash = 0L;
                                    dsbVar.file_reference = new byte[0];
                                    dsbVar.date = lgcVar.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    dsbVar.mime_type = sb.toString();
                                    lgcVar.media.document.size = (int) file.length();
                                    lgcVar.media.document.dc_id = 0;
                                    gsb gsbVar = new gsb();
                                    gsbVar.duration = np6Var.c;
                                    gsbVar.title = np6Var.b;
                                    gsbVar.performer = np6Var.a;
                                    gsbVar.flags |= 3;
                                    lgcVar.media.document.attributes.add(gsbVar);
                                    jsb jsbVar = new jsb();
                                    jsbVar.file_name = file.getName();
                                    lgcVar.media.document.attributes.add(jsbVar);
                                    np6Var.e = new n57(p12Var.d.Q2, lgcVar, false, true);
                                    b20 a = b20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = pm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            np6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            np6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(np6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                        pm.h3(new nx1(p12Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        p12 p12Var2 = this.b;
                        p12Var2.c0();
                        p12Var2.Q.invalidate();
                        p12Var2.d.q1(p12Var2, 0);
                        return;
                }
            }
        };
        this.m0 = -1;
        this.p0 = new Runnable(this) { // from class: g12
            public final /* synthetic */ p12 b;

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
                        p12 p12Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    np6 np6Var = new np6();
                                    query.getInt(0);
                                    np6Var.a = query.getString(1);
                                    np6Var.b = query.getString(2);
                                    np6Var.d = query.getString(3);
                                    np6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(np6Var.d);
                                    lgc lgcVar = new lgc();
                                    lgcVar.out = true;
                                    lgcVar.id = i4;
                                    lgcVar.peer_id = new umc();
                                    umc umcVar = new umc();
                                    lgcVar.from_id = umcVar;
                                    ylc ylcVar = lgcVar.peer_id;
                                    long e = yhf.h(p12Var.d.Q2).e();
                                    umcVar.user_id = e;
                                    ylcVar.user_id = e;
                                    lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                                    lgcVar.message = "";
                                    lgcVar.attachPath = np6Var.d;
                                    kec kecVar = new kec();
                                    lgcVar.media = kecVar;
                                    kecVar.flags |= 3;
                                    kecVar.document = new rsb();
                                    lgcVar.flags |= 768;
                                    String F = sc4.F(file);
                                    dsb dsbVar = lgcVar.media.document;
                                    dsbVar.id = 0L;
                                    dsbVar.access_hash = 0L;
                                    dsbVar.file_reference = new byte[0];
                                    dsbVar.date = lgcVar.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    dsbVar.mime_type = sb.toString();
                                    lgcVar.media.document.size = (int) file.length();
                                    lgcVar.media.document.dc_id = 0;
                                    gsb gsbVar = new gsb();
                                    gsbVar.duration = np6Var.c;
                                    gsbVar.title = np6Var.b;
                                    gsbVar.performer = np6Var.a;
                                    gsbVar.flags |= 3;
                                    lgcVar.media.document.attributes.add(gsbVar);
                                    jsb jsbVar = new jsb();
                                    jsbVar.file_name = file.getName();
                                    lgcVar.media.document.attributes.add(jsbVar);
                                    np6Var.e = new n57(p12Var.d.Q2, lgcVar, false, true);
                                    b20 a = b20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = pm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            np6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            np6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(np6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                        pm.h3(new nx1(p12Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        p12 p12Var2 = this.b;
                        p12Var2.c0();
                        p12Var2.Q.invalidate();
                        p12Var2.d.q1(p12Var2, 0);
                        return;
                }
            }
        };
        this.s0 = -1;
        this.u0 = new Runnable(this) { // from class: g12
            public final /* synthetic */ p12 b;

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
                        p12 p12Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    np6 np6Var = new np6();
                                    query.getInt(0);
                                    np6Var.a = query.getString(1);
                                    np6Var.b = query.getString(2);
                                    np6Var.d = query.getString(3);
                                    np6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(np6Var.d);
                                    lgc lgcVar = new lgc();
                                    lgcVar.out = true;
                                    lgcVar.id = i4;
                                    lgcVar.peer_id = new umc();
                                    umc umcVar = new umc();
                                    lgcVar.from_id = umcVar;
                                    ylc ylcVar = lgcVar.peer_id;
                                    long e = yhf.h(p12Var.d.Q2).e();
                                    umcVar.user_id = e;
                                    ylcVar.user_id = e;
                                    lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                                    lgcVar.message = "";
                                    lgcVar.attachPath = np6Var.d;
                                    kec kecVar = new kec();
                                    lgcVar.media = kecVar;
                                    kecVar.flags |= 3;
                                    kecVar.document = new rsb();
                                    lgcVar.flags |= 768;
                                    String F = sc4.F(file);
                                    dsb dsbVar = lgcVar.media.document;
                                    dsbVar.id = 0L;
                                    dsbVar.access_hash = 0L;
                                    dsbVar.file_reference = new byte[0];
                                    dsbVar.date = lgcVar.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    dsbVar.mime_type = sb.toString();
                                    lgcVar.media.document.size = (int) file.length();
                                    lgcVar.media.document.dc_id = 0;
                                    gsb gsbVar = new gsb();
                                    gsbVar.duration = np6Var.c;
                                    gsbVar.title = np6Var.b;
                                    gsbVar.performer = np6Var.a;
                                    gsbVar.flags |= 3;
                                    lgcVar.media.document.attributes.add(gsbVar);
                                    jsb jsbVar = new jsb();
                                    jsbVar.file_name = file.getName();
                                    lgcVar.media.document.attributes.add(jsbVar);
                                    np6Var.e = new n57(p12Var.d.Q2, lgcVar, false, true);
                                    b20 a = b20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = pm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            np6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            np6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(np6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                        pm.h3(new nx1(p12Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        p12 p12Var2 = this.b;
                        p12Var2.c0();
                        p12Var2.Q.invalidate();
                        p12Var2.d.q1(p12Var2, 0);
                        return;
                }
            }
        };
        this.A0 = -1000000000;
        jq7.f(this.d.Q2).b(this, jq7.h2);
        jq7.f(this.d.Q2).b(this, jq7.j2);
        jq7.f(this.d.Q2).b(this, jq7.i2);
        jq7.f(this.d.Q2).b(this, jq7.a4);
        this.V = true;
        Utilities.e.b(new Runnable(this) { // from class: g12
            public final /* synthetic */ p12 b;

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
                        p12 p12Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    np6 np6Var = new np6();
                                    query.getInt(0);
                                    np6Var.a = query.getString(1);
                                    np6Var.b = query.getString(2);
                                    np6Var.d = query.getString(3);
                                    np6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(np6Var.d);
                                    lgc lgcVar = new lgc();
                                    lgcVar.out = true;
                                    lgcVar.id = i4;
                                    lgcVar.peer_id = new umc();
                                    umc umcVar = new umc();
                                    lgcVar.from_id = umcVar;
                                    ylc ylcVar = lgcVar.peer_id;
                                    long e = yhf.h(p12Var.d.Q2).e();
                                    umcVar.user_id = e;
                                    ylcVar.user_id = e;
                                    lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                                    lgcVar.message = "";
                                    lgcVar.attachPath = np6Var.d;
                                    kec kecVar = new kec();
                                    lgcVar.media = kecVar;
                                    kecVar.flags |= 3;
                                    kecVar.document = new rsb();
                                    lgcVar.flags |= 768;
                                    String F = sc4.F(file);
                                    dsb dsbVar = lgcVar.media.document;
                                    dsbVar.id = 0L;
                                    dsbVar.access_hash = 0L;
                                    dsbVar.file_reference = new byte[0];
                                    dsbVar.date = lgcVar.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    dsbVar.mime_type = sb.toString();
                                    lgcVar.media.document.size = (int) file.length();
                                    lgcVar.media.document.dc_id = 0;
                                    gsb gsbVar = new gsb();
                                    gsbVar.duration = np6Var.c;
                                    gsbVar.title = np6Var.b;
                                    gsbVar.performer = np6Var.a;
                                    gsbVar.flags |= 3;
                                    lgcVar.media.document.attributes.add(gsbVar);
                                    jsb jsbVar = new jsb();
                                    jsbVar.file_name = file.getName();
                                    lgcVar.media.document.attributes.add(jsbVar);
                                    np6Var.e = new n57(p12Var.d.Q2, lgcVar, false, true);
                                    b20 a = b20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = pm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            np6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            np6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(np6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                        pm.h3(new nx1(p12Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        p12 p12Var2 = this.b;
                        p12Var2.c0();
                        p12Var2.Q.invalidate();
                        p12Var2.d.q1(p12Var2, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.N = frameLayout;
        x02 x02Var = new x02(this.d, aveVar, context);
        this.O = x02Var;
        d12 d12Var = new d12(context, this.d, new j12(this));
        this.Q = d12Var;
        x02Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        x02Var.r.addTextChangedListener(new u(this, (byte) 10));
        x02Var.r.setHint(md6.M0(2131745269, null));
        frameLayout.addView(d12Var, f2i.g());
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += this.d.W.c;
        frameLayout.addView(x02Var, d);
        gk3 gk3Var = new gk3(context);
        this.R = gk3Var;
        gk3Var.setPadding(pm.M(11.0f), pm.M(21.0f), pm.M(11.0f), pm.M(21.0f));
        final byte b5 = 4;
        gk3Var.setOnAnimatedHeightChangedListener(new Runnable(this) { // from class: g12
            public final /* synthetic */ p12 b;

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
                        p12 p12Var = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    np6 np6Var = new np6();
                                    query.getInt(0);
                                    np6Var.a = query.getString(1);
                                    np6Var.b = query.getString(2);
                                    np6Var.d = query.getString(3);
                                    np6Var.c = (int) (query.getLong(4) / 1000);
                                    query.getString(5);
                                    File file = new File(np6Var.d);
                                    lgc lgcVar = new lgc();
                                    lgcVar.out = true;
                                    lgcVar.id = i4;
                                    lgcVar.peer_id = new umc();
                                    umc umcVar = new umc();
                                    lgcVar.from_id = umcVar;
                                    ylc ylcVar = lgcVar.peer_id;
                                    long e = yhf.h(p12Var.d.Q2).e();
                                    umcVar.user_id = e;
                                    ylcVar.user_id = e;
                                    lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                                    lgcVar.message = "";
                                    lgcVar.attachPath = np6Var.d;
                                    kec kecVar = new kec();
                                    lgcVar.media = kecVar;
                                    kecVar.flags |= 3;
                                    kecVar.document = new rsb();
                                    lgcVar.flags |= 768;
                                    String F = sc4.F(file);
                                    dsb dsbVar = lgcVar.media.document;
                                    dsbVar.id = 0L;
                                    dsbVar.access_hash = 0L;
                                    dsbVar.file_reference = new byte[0];
                                    dsbVar.date = lgcVar.date;
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("audio/");
                                    if (F.length() <= 0) {
                                        F = "mp3";
                                    }
                                    sb.append(F);
                                    dsbVar.mime_type = sb.toString();
                                    lgcVar.media.document.size = (int) file.length();
                                    lgcVar.media.document.dc_id = 0;
                                    gsb gsbVar = new gsb();
                                    gsbVar.duration = np6Var.c;
                                    gsbVar.title = np6Var.b;
                                    gsbVar.performer = np6Var.a;
                                    gsbVar.flags |= 3;
                                    lgcVar.media.document.attributes.add(gsbVar);
                                    jsb jsbVar = new jsb();
                                    jsbVar.file_name = file.getName();
                                    lgcVar.media.document.attributes.add(jsbVar);
                                    np6Var.e = new n57(p12Var.d.Q2, lgcVar, false, true);
                                    b20 a = b20.a(file);
                                    if (a != null && a.o != null) {
                                        int M = pm.M(44.0f);
                                        Bitmap bitmap = a.o;
                                        if (bitmap.getWidth() > M || bitmap.getHeight() > M) {
                                            float f = M;
                                            float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                            np6Var.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                        } else {
                                            np6Var.e.J1 = bitmap;
                                        }
                                    }
                                    arrayList.add(np6Var);
                                    i4--;
                                } finally {
                                }
                            }
                            query.close();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                        pm.h3(new nx1(p12Var, arrayList, (byte) 10));
                        return;
                    case 2:
                        this.b.e0();
                        return;
                    case 3:
                        this.b.g0();
                        return;
                    default:
                        p12 p12Var2 = this.b;
                        p12Var2.c0();
                        p12Var2.Q.invalidate();
                        p12Var2.d.q1(p12Var2, 0);
                        return;
                }
            }
        });
        if (f12Var.n1 != null) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            gk3Var.addView(frameLayout2);
            gk3Var.j(frameLayout2, true, false);
            FragmentContextView l12Var = new l12(this, context, f12Var.n1, frameLayout, aveVar, frameLayout2);
            viewGroup = frameLayout;
            frameLayout2.addView(l12Var);
            gk3Var.setCallFragmentContextView(l12Var);
        } else {
            viewGroup = frameLayout;
        }
        FrameLayout.LayoutParams d2 = f2i.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = s98.u(27.0f, this.d.W.c, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        viewGroup.addView(gk3Var, d2);
        za zaVar = new za(this, context, f12Var.Q2, new d(this, (byte) 27), new j12(this), new j12(this), aveVar);
        this.P = zaVar;
        zaVar.j3.r = false;
        zaVar.z1();
        setBlur3Capture(zaVar);
        this.r = true;
        this.n = true;
        zaVar.setClipToPadding(false);
        zaVar.setHorizontalScrollBarEnabled(false);
        zaVar.setVerticalScrollBarEnabled(false);
        addView(zaVar, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        fwe.l(zaVar, 21, eve.u5, aveVar);
        zaVar.setOnScrollListener(new x(this, (byte) 18));
        addView(viewGroup, f2i.e(-1, jq7.d3, 51));
        zaVar.j3.O(false);
        c0();
        int i = this.d.Q2;
        this.b0 = new md7(i, yhf.h(i).e());
    }

    private void setAllowNestedScrollIfShown(boolean z) {
        f12 f12Var = this.d;
        if (f12Var.K1 == this || f12Var.L1 == this) {
            f12Var.M = z;
        }
    }

    @Override // t02
    public final void B() {
        this.a0.clear();
    }

    @Override // t02
    public final void C() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().l(true, true, false, false);
        }
        this.g0 = null;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            this.Q.setFadeAlpha(f);
        }
    }

    @Override // t02
    public final void M(int i, int i2) {
        this.l0 = i2;
        c0();
    }

    @Override // t02
    public final void T(t02 t02Var) {
        e0();
        this.b0.b();
        za zaVar = this.P;
        zaVar.i3.g1(0, 0);
        zaVar.j3.O(false);
    }

    @Override // t02
    public final void V() {
        this.P.E0(0);
    }

    @Override // t02
    public final boolean W(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.a0;
        if (hashSet.size() == 0 || this.f0 == null || this.U) {
            return false;
        }
        this.U = true;
        final ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((np6) it.next()).e);
        }
        f12 f12Var = this.d;
        return sk.Y(f12Var.Q2, f12Var.k0(), f12Var.e0() + arrayList.size(), new xjf() { // from class: k12
            @Override // xjf
            public final void a(Object obj) {
                p12 p12Var = p12.this;
                m12 m12Var = p12Var.f0;
                f12 f12Var2 = p12Var.d;
                m12Var.e(arrayList, f12Var2.j0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                f12Var2.V(true);
            }
        }, 0L);
    }

    @Override // t02
    public final boolean Z() {
        return false;
    }

    public final void c0() {
        int i;
        f12 f12Var = this.d;
        if (f12Var.B2.J() > pm.M(20.0f)) {
            i = pm.M(8.0f);
            setAllowNestedScrollIfShown(false);
        } else {
            boolean l = f12Var.l();
            int i2 = this.l0;
            i = l ? (int) (i2 / 3.5f) : (i2 / 5) << 1;
            setAllowNestedScrollIfShown(true);
        }
        this.P.setPadding(0, (int) (this.R.c(0.0f) + pm.M(56.0f) + i + f12Var.W.c), 0, this.f);
    }

    public final void d0(zef zefVar, View view) {
        if (zefVar != null) {
            int i = zefVar.d;
            if (i == this.j0) {
                this.b0.b();
                return;
            } else if (i == this.h0) {
                e0();
                return;
            } else if (i == this.i0) {
                g0();
                return;
            }
        }
        if (view instanceof wda) {
            wda wdaVar = (wda) view;
            np6 np6Var = (np6) wdaVar.getTag();
            f12 f12Var = this.d;
            f12Var.getClass();
            int i2 = 1;
            if (f12Var.L0) {
                this.U = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(np6Var.e);
                this.f0.e(arrayList, f12Var.j0().getText(), false, 0, 0, 0L, false, 0L);
            } else {
                HashSet hashSet = this.a0;
                if (hashSet.contains(np6Var)) {
                    hashSet.remove(np6Var);
                    zefVar.e = false;
                    wdaVar.e(false, true);
                    i2 = 2;
                } else {
                    if (this.T >= 0) {
                        int size = hashSet.size();
                        int i3 = this.T;
                        if (size >= i3) {
                            String a0 = md6.a0(null, null, 2131746983, md6.G(i3, "Files", new Object[0]));
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.c, getContext());
                            String M0 = md6.M0(R.string.AppName, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            bfVar.X = a0;
                            b50.v(null, 2131747363, alertDialog$Builder, null);
                            return;
                        }
                    }
                    zefVar.e = true;
                    hashSet.add(np6Var);
                    wdaVar.e(true, true);
                }
            }
            f12Var.m1(i2);
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.i2;
        int i4 = jq7.j2;
        za zaVar = this.P;
        int i5 = jq7.h2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == jq7.a4 && objArr[0] == this.b0 && zaVar != null) {
                zaVar.j3.O(true);
                return;
            }
            return;
        }
        if (i == i5 || i == i3) {
            int childCount = zaVar.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = zaVar.getChildAt(i6);
                if (childAt instanceof wda) {
                    wda wdaVar = (wda) childAt;
                    if (wdaVar.getMessage() != null) {
                        wdaVar.h(false, true);
                    }
                }
            }
            return;
        }
        if (i == i4 && ((n57) objArr[0]).T == 0) {
            int childCount2 = zaVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = zaVar.getChildAt(i7);
                if (childAt2 instanceof wda) {
                    wda wdaVar2 = (wda) childAt2;
                    if (wdaVar2.getMessage() != null) {
                        wdaVar2.h(false, true);
                    }
                }
            }
        }
    }

    public final void e0() {
        pm.r(this.p0);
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
        rd7 w1 = rd7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.m0;
        byte b2 = 1;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.m0 = -1;
        }
        uee ueeVar = new uee();
        ueeVar.filter = new mhc();
        String str2 = this.S;
        this.n0 = str2;
        if (str2 == null) {
            str2 = "";
        }
        ueeVar.q = str2;
        ueeVar.limit = arrayList.isEmpty() ? 3 : 15;
        if (arrayList.size() > 0) {
            n57 n57Var = ((np6) b50.g(1, arrayList)).e;
            ueeVar.offset_id = n57Var.j1();
            ueeVar.offset_rate = this.q0;
            ueeVar.offset_peer = w1.n1(n57.G1(n57Var.k.peer_id));
        } else {
            ueeVar.offset_rate = 0;
            ueeVar.offset_id = 0;
            ueeVar.offset_peer = new z2c();
        }
        this.m0 = connectionsManager.sendRequestTyped(ueeVar, new mc(b), new i12(this, w1, i, b2));
        h0();
    }

    public final void g0() {
        String str;
        pm.r(this.u0);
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
        rd7 w1 = rd7.w1(i);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        int i2 = this.s0;
        if (i2 >= 0) {
            connectionsManager.cancelRequest(i2, true);
            this.s0 = -1;
        }
        String str2 = (String) w1.r4.X.g;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        w8d w8dVar = this.w0;
        if (w8dVar == null) {
            TLObject g2 = w1.g2(str2);
            w8dVar = g2 instanceof w8d ? (w8d) g2 : null;
            this.w0 = w8dVar;
        }
        if (w8dVar == null) {
            if (this.x0 || this.y0) {
                return;
            }
            this.x0 = true;
            w1.e2().Q(str2, null, new aw1(this, w1, (byte) 5));
            return;
        }
        w8d f = yhf.h(i).f();
        xae xaeVar = new xae();
        xaeVar.bot = w1.u1(this.w0);
        xaeVar.peer = rd7.q1(f);
        if (this.e0.isEmpty() || (str = this.z0) == null) {
            str = "";
        }
        xaeVar.offset = str;
        String str3 = this.S;
        String str4 = str3 != null ? str3 : "";
        this.t0 = str4;
        xaeVar.query = str4;
        this.s0 = connectionsManager.sendRequestTyped(xaeVar, new mc(b), new i12(this, w1, i, b));
        h0();
    }

    @Override // t02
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
                int M = (((i - pm.M(56.0f)) - ((int) this.R.c(0.0f))) - this.d.W.c) - pm.M(8.0f);
                int i3 = (M <= 0 || !z) ? 0 : M;
                wn0 wn0Var = this.M;
                if (M < 0 || !z) {
                    wn0Var.a(true, true);
                    M = i3;
                } else {
                    wn0Var.a(false, true);
                }
                this.N.setTranslationY(M);
                return pm.M(12.0f) + M;
            }
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // t02
    public int getFirstOffset() {
        return pm.M(4.0f) + getListTopPadding();
    }

    @Override // t02
    public int getListTopPadding() {
        return (this.P.getPaddingTop() - pm.M(56.0f)) - ((int) this.R.c(0.0f));
    }

    public ArrayList<n57> getSelected() {
        ArrayList<n57> arrayList = new ArrayList<>();
        Iterator it = this.a0.iterator();
        while (it.hasNext()) {
            arrayList.add(((np6) it.next()).e);
        }
        return arrayList;
    }

    @Override // t02
    public int getSelectedItemsCount() {
        return this.a0.size();
    }

    @Override // t02
    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        int i = eve.u5;
        za zaVar = this.P;
        arrayList.add(new hwe(zaVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(zaVar, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.c6));
        arrayList.add(new hwe(zaVar, 0, new Class[]{View.class}, eve.h0, (Drawable[]) null, (gwe) null, eve.X6));
        arrayList.add(new hwe(zaVar, TLObject.FLAG_13, new Class[]{wda.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.c7));
        arrayList.add(new hwe(zaVar, TLObject.FLAG_14, new Class[]{wda.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.e7));
        arrayList.add(new hwe(zaVar, 4, new Class[]{wda.class}, eve.Z2, (Drawable[]) null, (gwe) null, eve.A6));
        arrayList.add(new hwe(zaVar, 4, new Class[]{wda.class}, eve.a3, (Drawable[]) null, (gwe) null, eve.t6));
        return arrayList;
    }

    public final void h0() {
        g12 g12Var = this.k0;
        pm.r(g12Var);
        pm.h3(g12Var);
    }

    @Override // t02
    public final boolean s() {
        return this.O.h();
    }

    public void setDelegate(m12 m12Var) {
        this.f0 = m12Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.T = i;
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public void setupBlurredSearchField(bn0 bn0Var) {
        ave aveVar = this.c;
        x02 x02Var = this.O;
        if (x02Var != null) {
            x02Var.setupBlurredBackground(bn0Var.c(x02Var, n3h.o(aveVar), false));
        }
        gk3 gk3Var = this.R;
        if (gk3Var != null) {
            zm0 c = bn0Var.c(gk3Var, n3h.o(aveVar), false);
            c.s(pm.M(24.0f));
            c.r(pm.M(7.0f));
            gk3Var.setBlurredBackground(c);
        }
    }

    @Override // t02
    public final void w() {
        C();
        f12 f12Var = this.d;
        jq7.f(f12Var.Q2).n(this, jq7.h2);
        int i = f12Var.Q2;
        jq7.f(i).n(this, jq7.j2);
        jq7.f(i).n(this, jq7.i2);
        jq7.f(i).n(this, jq7.a4);
    }

    @Override // t02
    public final boolean x() {
        if (this.g0 != null && MediaController.x().H(this.g0)) {
            MediaController.x().l(true, true, false, false);
        }
        return false;
    }

    @Override // t02
    public final void u() {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}

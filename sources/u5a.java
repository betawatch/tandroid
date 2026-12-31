// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u5a extends sz0 implements ss7, js3, ka4 {
    public String A2;
    public int B2;
    public final s5a C2;
    public boolean D2;
    public final zn0 R1;
    public final int S1;
    public boolean T1;
    public final u5a U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final bg7 Y1;
    public final yjf Z1;
    public z77 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final r12 e2;
    public final ts3 f2;
    public final g45 g2;
    public final xc0 h2;
    public kgf i2;
    public z77 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final s5a r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public s8d w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [s5a] */
    /* JADX WARN: Type inference failed for: r1v3, types: [s5a] */
    public u5a(Context context, boolean z, u5a u5aVar, yjf yjfVar, j63 j63Var) {
        super(2, (wue) j63Var, context, true);
        en0 en0Var;
        final byte b = 2;
        final byte b2 = 1;
        t43 t43Var = t43.h;
        this.R1 = new zn0(0, this, t43Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) { // from class: s5a
            public final /* synthetic */ u5a b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v2 */
            /* JADX WARN: Type inference failed for: r3v23 */
            /* JADX WARN: Type inference failed for: r3v3, types: [int] */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v19 */
            /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
            @Override // java.lang.Runnable
            public final void run() {
                switch (b2) {
                    case 0:
                        u5a u5aVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        ?? r3 = 3;
                        ?? r4 = 1;
                        try {
                            ?? query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    try {
                                        query.getInt(0);
                                        String string = query.getString(r4);
                                        String string2 = query.getString(2);
                                        String string3 = query.getString(r3);
                                        int i2 = (int) (query.getLong(4) / 1000);
                                        query.getString(5);
                                        File file = new File(string3);
                                        thc thcVar = new thc();
                                        thcVar.out = r4;
                                        thcVar.id = i;
                                        thcVar.peer_id = new wnc();
                                        wnc wncVar = new wnc();
                                        thcVar.from_id = wncVar;
                                        bnc bncVar = thcVar.peer_id;
                                        this = r3;
                                        try {
                                            long e = zhf.h(u5aVar2.a).e();
                                            wncVar.user_id = e;
                                            bncVar.user_id = e;
                                            thcVar.date = (int) (System.currentTimeMillis() / 1000);
                                            thcVar.message = "";
                                            thcVar.attachPath = string3;
                                            rfc rfcVar = new rfc();
                                            thcVar.media = rfcVar;
                                            rfcVar.flags |= 3;
                                            rfcVar.document = new TLRPC.TL_document();
                                            thcVar.flags |= 768;
                                            String F = le4.F(file);
                                            TLRPC.Document document = thcVar.media.document;
                                            document.id = 0L;
                                            document.access_hash = 0L;
                                            document.file_reference = new byte[0];
                                            document.date = thcVar.date;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("audio/");
                                            if (F.length() <= 0) {
                                                F = "mp3";
                                            }
                                            sb.append(F);
                                            document.mime_type = sb.toString();
                                            thcVar.media.document.size = (int) file.length();
                                            thcVar.media.document.dc_id = 0;
                                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                            tL_documentAttributeAudio.duration = i2;
                                            tL_documentAttributeAudio.title = string2;
                                            tL_documentAttributeAudio.performer = string;
                                            tL_documentAttributeAudio.flags |= 3;
                                            thcVar.media.document.attributes.add(tL_documentAttributeAudio);
                                            mvb mvbVar = new mvb();
                                            mvbVar.file_name = file.getName();
                                            thcVar.media.document.attributes.add(mvbVar);
                                            arrayList.add(new z77(u5aVar2.a, thcVar, false, true));
                                            i--;
                                            r4 = 1;
                                            r3 = this;
                                        } catch (Throwable th) {
                                            th = th;
                                            Throwable th2 = th;
                                            if (query == 0) {
                                                throw th2;
                                            }
                                            try {
                                                query.close();
                                                throw th2;
                                            } catch (Throwable th3) {
                                                th2.addSuppressed(th3);
                                                throw th2;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        qe4.g(e, true);
                                        pm.h3(new s2a(u5aVar2, arrayList, this == true ? (byte) 1 : (byte) 0));
                                        return;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    this = r3;
                                }
                            }
                            this = r3;
                            query.close();
                        } catch (Exception e3) {
                            e = e3;
                            this = 3;
                        }
                        pm.h3(new s2a(u5aVar2, arrayList, this == true ? (byte) 1 : (byte) 0));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.z2 = -1;
        this.B2 = -2000000000;
        this.C2 = new Runnable(this) { // from class: s5a
            public final /* synthetic */ u5a b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v2 */
            /* JADX WARN: Type inference failed for: r3v23 */
            /* JADX WARN: Type inference failed for: r3v3, types: [int] */
            /* JADX WARN: Type inference failed for: r4v1 */
            /* JADX WARN: Type inference failed for: r4v19 */
            /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
            @Override // java.lang.Runnable
            public final void run() {
                switch (b) {
                    case 0:
                        u5a u5aVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        ?? r3 = 3;
                        ?? r4 = 1;
                        try {
                            ?? query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                try {
                                    try {
                                        query.getInt(0);
                                        String string = query.getString(r4);
                                        String string2 = query.getString(2);
                                        String string3 = query.getString(r3);
                                        int i2 = (int) (query.getLong(4) / 1000);
                                        query.getString(5);
                                        File file = new File(string3);
                                        thc thcVar = new thc();
                                        thcVar.out = r4;
                                        thcVar.id = i;
                                        thcVar.peer_id = new wnc();
                                        wnc wncVar = new wnc();
                                        thcVar.from_id = wncVar;
                                        bnc bncVar = thcVar.peer_id;
                                        this = r3;
                                        try {
                                            long e = zhf.h(u5aVar2.a).e();
                                            wncVar.user_id = e;
                                            bncVar.user_id = e;
                                            thcVar.date = (int) (System.currentTimeMillis() / 1000);
                                            thcVar.message = "";
                                            thcVar.attachPath = string3;
                                            rfc rfcVar = new rfc();
                                            thcVar.media = rfcVar;
                                            rfcVar.flags |= 3;
                                            rfcVar.document = new TLRPC.TL_document();
                                            thcVar.flags |= 768;
                                            String F = le4.F(file);
                                            TLRPC.Document document = thcVar.media.document;
                                            document.id = 0L;
                                            document.access_hash = 0L;
                                            document.file_reference = new byte[0];
                                            document.date = thcVar.date;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("audio/");
                                            if (F.length() <= 0) {
                                                F = "mp3";
                                            }
                                            sb.append(F);
                                            document.mime_type = sb.toString();
                                            thcVar.media.document.size = (int) file.length();
                                            thcVar.media.document.dc_id = 0;
                                            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                            tL_documentAttributeAudio.duration = i2;
                                            tL_documentAttributeAudio.title = string2;
                                            tL_documentAttributeAudio.performer = string;
                                            tL_documentAttributeAudio.flags |= 3;
                                            thcVar.media.document.attributes.add(tL_documentAttributeAudio);
                                            mvb mvbVar = new mvb();
                                            mvbVar.file_name = file.getName();
                                            thcVar.media.document.attributes.add(mvbVar);
                                            arrayList.add(new z77(u5aVar2.a, thcVar, false, true));
                                            i--;
                                            r4 = 1;
                                            r3 = this;
                                        } catch (Throwable th) {
                                            th = th;
                                            Throwable th2 = th;
                                            if (query == 0) {
                                                throw th2;
                                            }
                                            try {
                                                query.close();
                                                throw th2;
                                            } catch (Throwable th3) {
                                                th2.addSuppressed(th3);
                                                throw th2;
                                            }
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        qe4.g(e, true);
                                        pm.h3(new s2a(u5aVar2, arrayList, this == true ? (byte) 1 : (byte) 0));
                                        return;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    this = r3;
                                }
                            }
                            this = r3;
                            query.close();
                        } catch (Exception e3) {
                            e = e3;
                            this = 3;
                        }
                        pm.h3(new s2a(u5aVar2, arrayList, this == true ? (byte) 1 : (byte) 0));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.t1 = 0.35f;
        D();
        P0();
        this.B1 = pm.M(4.0f);
        this.C1 = pm.M(-20.0f);
        this.T1 = z;
        this.S1 = ls3.q(this.a).k();
        this.U1 = u5aVar;
        this.Z1 = yjfVar;
        g45 d = this.Y0.d(new t5a(this));
        this.g2 = d;
        final byte b3 = 0;
        if (Build.VERSION.SDK_INT < 31 || !oia.f()) {
            this.f2 = null;
            en0Var = new en0(d, d, d);
        } else {
            ts3 ts3Var = new ts3(false);
            this.f2 = ts3Var;
            this.Y0.a(ts3Var);
            k45 k45Var = new k45(d);
            k45Var.f = d;
            k45Var.d = ts3Var;
            k45Var.e = -2;
            en0Var = new en0(k45Var, k45Var, k45Var);
            en0Var.k = true;
            int M = a3i.e(262144) ? pm.M(8.0f) : pm.M(48.0f);
            en0Var.d = M;
            en0Var.e = M;
            en0Var.j = this.Y0;
        }
        this.h2 = new xc0(this, (byte) 11);
        int i = ave.U6;
        r12 r12Var = new r12(context, i, j63Var);
        this.e2 = r12Var;
        r12Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        vs4 vs4Var = new vs4(context, j63Var);
        vs4Var.r.setOnFocusChangeListener(new mv3(this, (byte) 4));
        vs4Var.x = true;
        vs4Var.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
        vs4Var.updateColors();
        vs4Var.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
        vs4Var.r.addTextChangedListener(new ez4(this, (byte) 25));
        vs4Var.r.setHint(rf6.M0(2131745365, null));
        frameLayout.addView(r12Var, g2i.g());
        frameLayout.addView(vs4Var, g2i.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        vs4Var.setupBlurredBackground(en0Var.c(vs4Var, u3h.o(j63Var), false));
        frameLayout.setPadding(pm.M(8.0f) + this.v0, 0, pm.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, g2i.e(-1, -2, 55));
        p0(i);
        rb9 rb9Var = this.m1;
        int i2 = this.v0;
        rb9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43Var);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        if (z) {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) { // from class: s5a
                    public final /* synthetic */ u5a b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r3v1 */
                    /* JADX WARN: Type inference failed for: r3v2 */
                    /* JADX WARN: Type inference failed for: r3v23 */
                    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
                    /* JADX WARN: Type inference failed for: r4v1 */
                    /* JADX WARN: Type inference failed for: r4v19 */
                    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (b3) {
                            case 0:
                                u5a u5aVar2 = this.b;
                                String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                                ArrayList arrayList = new ArrayList();
                                ?? r3 = 3;
                                ?? r4 = 1;
                                try {
                                    ?? query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                                    int i3 = -2000000000;
                                    while (query.moveToNext()) {
                                        try {
                                            try {
                                                query.getInt(0);
                                                String string = query.getString(r4);
                                                String string2 = query.getString(2);
                                                String string3 = query.getString(r3);
                                                int i22 = (int) (query.getLong(4) / 1000);
                                                query.getString(5);
                                                File file = new File(string3);
                                                thc thcVar = new thc();
                                                thcVar.out = r4;
                                                thcVar.id = i3;
                                                thcVar.peer_id = new wnc();
                                                wnc wncVar = new wnc();
                                                thcVar.from_id = wncVar;
                                                bnc bncVar = thcVar.peer_id;
                                                this = r3;
                                                try {
                                                    long e = zhf.h(u5aVar2.a).e();
                                                    wncVar.user_id = e;
                                                    bncVar.user_id = e;
                                                    thcVar.date = (int) (System.currentTimeMillis() / 1000);
                                                    thcVar.message = "";
                                                    thcVar.attachPath = string3;
                                                    rfc rfcVar = new rfc();
                                                    thcVar.media = rfcVar;
                                                    rfcVar.flags |= 3;
                                                    rfcVar.document = new TLRPC.TL_document();
                                                    thcVar.flags |= 768;
                                                    String F = le4.F(file);
                                                    TLRPC.Document document = thcVar.media.document;
                                                    document.id = 0L;
                                                    document.access_hash = 0L;
                                                    document.file_reference = new byte[0];
                                                    document.date = thcVar.date;
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append("audio/");
                                                    if (F.length() <= 0) {
                                                        F = "mp3";
                                                    }
                                                    sb.append(F);
                                                    document.mime_type = sb.toString();
                                                    thcVar.media.document.size = (int) file.length();
                                                    thcVar.media.document.dc_id = 0;
                                                    TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                                    tL_documentAttributeAudio.duration = i22;
                                                    tL_documentAttributeAudio.title = string2;
                                                    tL_documentAttributeAudio.performer = string;
                                                    tL_documentAttributeAudio.flags |= 3;
                                                    thcVar.media.document.attributes.add(tL_documentAttributeAudio);
                                                    mvb mvbVar = new mvb();
                                                    mvbVar.file_name = file.getName();
                                                    thcVar.media.document.attributes.add(mvbVar);
                                                    arrayList.add(new z77(u5aVar2.a, thcVar, false, true));
                                                    i3--;
                                                    r4 = 1;
                                                    r3 = this;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    Throwable th2 = th;
                                                    if (query == 0) {
                                                        throw th2;
                                                    }
                                                    try {
                                                        query.close();
                                                        throw th2;
                                                    } catch (Throwable th3) {
                                                        th2.addSuppressed(th3);
                                                        throw th2;
                                                    }
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                qe4.g(e, true);
                                                pm.h3(new s2a(u5aVar2, arrayList, this == true ? (byte) 1 : (byte) 0));
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            this = r3;
                                        }
                                    }
                                    this = r3;
                                    query.close();
                                } catch (Exception e3) {
                                    e = e3;
                                    this = 3;
                                }
                                pm.h3(new s2a(u5aVar2, arrayList, this == true ? (byte) 1 : (byte) 0));
                                return;
                            case 1:
                                this.b.Y0();
                                return;
                            default:
                                this.b.X0();
                                return;
                        }
                    }
                });
            }
        } else {
            int i3 = this.a;
            bg7 bg7Var = new bg7(i3, zhf.h(i3).e());
            this.Y1 = bg7Var;
            bg7Var.b();
            Y0();
            X0();
        }
        this.m1.setOnScrollListener(new q87(this, (byte) 22));
        this.m1.setOnItemClickListener(new ws((Object) this, (Object) yjfVar, (Object) j63Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new t5a(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 == null) {
            return false;
        }
        String lowerCase = str3.toLowerCase();
        if (lowerCase.startsWith(str) || dd8.t(" ", str, lowerCase)) {
            return true;
        }
        String N3 = pm.N3(lowerCase);
        return N3.startsWith(str2) || N3.contains(" ".concat(str2));
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, false, new r5a(this, (byte) 0), this.K0);
        this.i2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override // sz0
    public final CharSequence E0() {
        return rf6.M0(2131744022, null);
    }

    @Override // sz0
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            r12 r12Var = this.e2;
            r12Var.setAlpha(f);
            r12Var.setVisibility(f > 0.0f ? 0 : 4);
        }
    }

    @Override // js3
    public final void S(String str) {
        z77 z77Var = this.a2;
        if (z77Var == null || !TextUtils.equals(z77Var.W0(), str)) {
            return;
        }
        this.Z1.a(this.a2);
        u5a u5aVar = this.U1;
        if (u5aVar != null) {
            u5aVar.dismiss();
        }
        dismiss();
    }

    public final int U0(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, boolean z2, boolean z3, int i) {
        int i2;
        int i3 = 0;
        if (arrayList2 != null && (!arrayList2.isEmpty() || z2)) {
            ArrayList arrayList3 = new ArrayList();
            String str2 = this.k2;
            String lowerCase = str2 == null ? null : str2.toLowerCase();
            String N3 = pm.N3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                z77 z77Var = (z77) obj;
                if (!z) {
                    z77Var.a6(this.k2, true);
                    arrayList3.add(z77Var);
                } else if (TextUtils.isEmpty(lowerCase) || arrayList2 == this.W1) {
                    z77Var.a6(null, true);
                    arrayList3.add(z77Var);
                } else {
                    String D1 = z77Var.D1(true);
                    String B1 = z77Var.B1(true);
                    if (Z0(lowerCase, N3, D1) || Z0(lowerCase, N3, B1)) {
                        z77Var.a6(this.k2, true);
                        arrayList3.add(z77Var);
                    }
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (arrayList.isEmpty() || arrayList.size() <= 1) {
                    i2 = 0;
                } else {
                    arrayList.add(aff.E(null));
                    i2 = pm.M(12.0f);
                }
                this.i2.V();
                arrayList.add(aff.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    u12 u12Var = new u12(this, (byte) 9);
                    int i5 = lia.b;
                    aff M = aff.M(lia.class);
                    M.H = (z77) obj2;
                    M.I = u12Var;
                    arrayList.add(M);
                    i2 += pm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(aff.p(4));
                    arrayList.add(aff.p(4));
                    arrayList.add(aff.p(4));
                    i2 += pm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    aff c = aff.c(i, R.drawable.arrow_more, rf6.M0(2131744862, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += pm.M(50.0f);
                }
                this.i2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void V0() {
        if (this.z2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.z2, true);
        }
        this.z2 = -1;
        this.s2 = "";
        this.t2 = false;
        this.X1.clear();
        this.u2 = false;
        this.v2 = false;
    }

    public final void W0() {
        if (this.q2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.q2, true);
        }
        this.q2 = -1;
        this.l2 = 0;
        this.W1.clear();
        this.n2 = false;
        this.o2 = false;
    }

    public final void X0() {
        String str;
        String str2 = (String) gg7.w1(this.a).r4.X.g;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String str3 = this.A2;
        String str4 = this.k2;
        if (str4 == null) {
            str4 = "";
        }
        if (!TextUtils.equals(str3, str4)) {
            V0();
        }
        if (this.u2 || TextUtils.isEmpty(this.k2) || this.k2.length() < 3) {
            return;
        }
        if (this.X1.isEmpty() || this.t2) {
            s8d s8dVar = this.w2;
            if (s8dVar == null) {
                TLObject g2 = gg7.w1(this.a).g2(str2);
                s8dVar = g2 instanceof s8d ? (s8d) g2 : null;
                this.w2 = s8dVar;
            }
            byte b = 1;
            if (s8dVar == null) {
                if (this.x2 || this.y2) {
                    return;
                }
                this.x2 = true;
                gg7.w1(this.a).e2().A(str2, null, new pk9(this, (byte) 4));
                return;
            }
            this.u2 = true;
            s8d f = zhf.h(this.a).f();
            sae saeVar = new sae();
            saeVar.bot = gg7.w1(this.a).u1(this.w2);
            saeVar.peer = gg7.q1(f);
            if (this.X1.isEmpty() || (str = this.s2) == null) {
                str = "";
            }
            saeVar.offset = str;
            String str5 = this.k2;
            String str6 = str5 != null ? str5 : "";
            this.A2 = str6;
            saeVar.query = str6;
            this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(saeVar, new mc((byte) 0), new r5a(this, b));
            this.i2.O(true);
        }
    }

    public final void Y0() {
        if (this.T1) {
            return;
        }
        String str = this.p2;
        String str2 = this.k2;
        if (str2 == null) {
            str2 = "";
        }
        if (!TextUtils.equals(str, str2)) {
            W0();
        }
        if (this.n2) {
            return;
        }
        ArrayList arrayList = this.W1;
        if (arrayList.isEmpty() || this.m2) {
            this.n2 = true;
            oee oeeVar = new oee();
            oeeVar.filter = new uic();
            String str3 = this.k2;
            String str4 = str3 != null ? str3 : "";
            this.p2 = str4;
            oeeVar.q = str4;
            oeeVar.limit = 20;
            if (arrayList.size() > 0) {
                z77 z77Var = (z77) c50.g(1, arrayList);
                oeeVar.offset_id = z77Var.j1();
                oeeVar.offset_rate = this.l2;
                oeeVar.offset_peer = gg7.w1(this.a).n1(z77.G1(z77Var.k.peer_id));
            } else {
                oeeVar.offset_rate = 0;
                oeeVar.offset_id = 0;
                oeeVar.offset_peer = new p4c();
            }
            this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(oeeVar, new zg5(this, (byte) 29));
            this.i2.O(true);
        }
    }

    public final void a1() {
        float f = pm.q.y;
        int i = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m, f));
        this.R1.a(f <= ((float) (org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + pm.m)), true);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.a4) {
            this.i2.O(true);
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        super.dismiss();
        if (this.j2 != null && MediaController.x().H(this.j2)) {
            MediaController.x().l(true, true, false, false);
        }
        this.j2 = null;
    }

    @Override // js3
    public final int getObserverTag() {
        return this.S1;
    }

    @Override // sy0
    public final void l0() {
        try {
            super.l0();
            g45 g45Var = this.g2;
            if (g45Var != null) {
                g45Var.a(ave.u0(ave.X5, this.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.a4);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.a4);
    }

    @Override // js3
    public final void G(boolean z) {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }

    @Override // js3
    public final void i(long j, long j2) {
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}

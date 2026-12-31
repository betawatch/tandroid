// default package

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class d87 {
    public b87 a;
    public b87 b;
    public b87 c;
    public nu1 d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final boolean s;
    public final boolean t;
    public boolean u;
    public tcd v;
    public URLSpan w;
    public qs1 x;

    public d87(boolean z, boolean z2, boolean z3) {
        this.i = z;
        this.s = z || z2;
        this.t = z3;
    }

    public static boolean a(String str, String str2) {
        if (str == null) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        Uri parse = Uri.parse(str);
        Uri parse2 = Uri.parse(str2);
        if (parse == parse2) {
            return true;
        }
        if (parse == null || parse2 == null || parse.getHost() == null || !parse.getHost().equalsIgnoreCase(parse2.getHost()) || parse.getPort() != parse2.getPort()) {
            return false;
        }
        String path = parse.getPath();
        if (path == null) {
            path = "";
        } else if (!path.endsWith("/")) {
            path = path.concat("/");
        }
        String path2 = parse2.getPath();
        if (path.equals(path2 != null ? path2.endsWith("/") ? path2 : path2.concat("/") : "")) {
            return parse.getQuery() == null ? parse2.getQuery() == null : parse.getQuery().equals(parse2.getQuery());
        }
        return false;
    }

    public final void b(z77 z77Var) {
        tcd tcdVar;
        this.w = null;
        if (z77Var != null) {
            CharSequence charSequence = z77Var.v;
            if (!(charSequence instanceof Spanned) || (tcdVar = this.v) == null || tcdVar.url == null) {
                return;
            }
            Spanned spanned = (Spanned) charSequence;
            URLSpan[] uRLSpanArr = (URLSpan[]) spanned.getSpans(0, spanned.length(), URLSpan.class);
            for (int i = 0; i < uRLSpanArr.length; i++) {
                if (a(uRLSpanArr[i].getURL(), this.v.url)) {
                    this.w = uRLSpanArr[i];
                    return;
                }
            }
        }
    }

    public final boolean c() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        b87 b87Var = this.b;
        if (b87Var != null && (arrayList3 = b87Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        b87 b87Var2 = this.a;
        if (b87Var2 != null && (arrayList2 = b87Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        b87 b87Var3 = this.c;
        return b87Var3 == null || (arrayList = b87Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        jfc jfcVar;
        this.g = false;
        this.h = false;
        this.i = nth.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            z77 z77Var = (z77) arrayList.get(i);
            if (!TextUtils.isEmpty(z77Var.z)) {
                this.g = true;
            }
            if (!this.i && (jfcVar = z77Var.k.fwd_from) != null && jfcVar.from_id == null && !arrayList2.contains(jfcVar.from_name)) {
                arrayList2.add(jfcVar.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        b87 b87Var = this.b;
        b87 b87Var2 = new b87(this, bool, 0, arrayList, j, b87Var != null ? b87Var.g : null);
        this.b = b87Var2;
        if (b87Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            z77 z77Var2 = (z77) arrayList.get(i2);
            if (z77Var2.D3()) {
                j2 = z77Var2.k.from_id.user_id;
            } else {
                iqb O0 = gg7.w1(z77Var2.K1).O0(Long.valueOf(z77Var2.k.peer_id.channel_id));
                j2 = -((gd2.T(O0) && O0.megagroup && z77Var2.y3()) ? z77Var2.k.fwd_from.from_id.channel_id : z77Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, tcd tcdVar, CharSequence charSequence, z77 z77Var, nu1 nu1Var, z77 z77Var2) {
        mfc mfcVar;
        fac facVar;
        mfc mfcVar2;
        fac facVar2;
        this.o = false;
        this.p = false;
        this.n = true;
        boolean z = this.v != tcdVar;
        this.v = tcdVar;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            CharSequence charSequence2 = charSequence == null ? "" : charSequence;
            b87 b87Var = this.c;
            boolean z2 = b87Var == null || z;
            if (b87Var == null && z77Var2 != null && (facVar2 = z77Var2.k) != null) {
                this.r = facVar2.invert_media;
                mfc mfcVar3 = facVar2.media;
                if (mfcVar3 != null && mfcVar3.force_small_media) {
                    this.q = true;
                }
            }
            thc thcVar = new thc();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(pm.q1(charSequence2))};
            wnc wncVar = new wnc();
            thcVar.peer_id = wncVar;
            wncVar.user_id = zhf.h(i).e();
            wnc wncVar2 = new wnc();
            thcVar.from_id = wncVar2;
            wncVar2.user_id = zhf.h(i).e();
            thcVar.entities = cw6.e0(i).Z(charSequenceArr, true, true);
            thcVar.message = charSequenceArr[0].toString();
            thcVar.invert_media = this.r;
            if (tcdVar != null) {
                thcVar.flags |= 512;
                ogc ogcVar = new ogc();
                thcVar.media = ogcVar;
                ogcVar.webpage = tcdVar;
                boolean z3 = this.q;
                ogcVar.force_large_media = !z3;
                ogcVar.force_small_media = z3;
                this.o = tcdVar.photo != null;
                this.p = z77.Y4(tcdVar.document);
            } else {
                this.o = false;
            }
            thcVar.out = true;
            thcVar.unread = false;
            if (z77Var != null) {
                thcVar.replyMessage = z77Var.k;
                jhc jhcVar = new jhc();
                thcVar.reply_to = jhcVar;
                if (nu1Var != null) {
                    jhcVar.quote_text = nu1Var.i;
                    int i2 = jhcVar.flags;
                    jhcVar.flags = i2 | 64;
                    ArrayList<fec> arrayList = nu1Var.j;
                    jhcVar.quote_entities = arrayList;
                    if (arrayList != null) {
                        jhcVar.flags = i2 | ws7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            z77 z77Var3 = new z77(i, thcVar, true, false);
            b87 b87Var2 = new b87(this, bool, 2, zo6.t(z77Var3), z77.E0(z77Var3.k), null);
            this.c = b87Var2;
            if (b87Var2.e.isEmpty()) {
                this.c = null;
            } else {
                z77 z77Var4 = (z77) this.c.e.get(0);
                CharSequence charSequence3 = z77Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = z77Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) z77Var4.v).getSpans(0, z77Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = z77Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !z77Var4.G0 && !z77Var4.P2 && (z77.s1(z77Var4.k) instanceof ogc) && (z77.s1(z77Var4.k).webpage instanceof edd);
                tcd tcdVar2 = z4 ? z77.s1(z77Var4.k).webpage : null;
                String str = tcdVar2 != null ? tcdVar2.type : null;
                this.o = z4 && !z77Var4.J3() && tcdVar2 != null && (tcdVar2.photo != null || z77.Y4(tcdVar2.document)) && !((TextUtils.isEmpty(tcdVar2.description) && TextUtils.isEmpty(tcdVar2.title)) || z77Var4.E4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && z77Var2 != null && (facVar = z77Var2.k) != null && (mfcVar2 = facVar.media) != null) {
                    this.q = mfcVar2.force_small_media || (z77Var4.O3() && !z77Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = z77Var4.O3();
                }
                fac facVar3 = z77Var4.k;
                if (facVar3 != null && (mfcVar = facVar3.media) != null) {
                    boolean z5 = this.q;
                    mfcVar.force_large_media = !z5;
                    mfcVar.force_small_media = z5;
                }
            }
        }
        qs1 qs1Var = this.x;
        if (qs1Var == null) {
            return;
        }
        d87 d87Var = qs1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = qs1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                s87 s87Var = (s87) view;
                FrameLayout frameLayout = s87Var.J;
                if (s87Var.a == 2) {
                    x87 x87Var = s87Var.L;
                    x87 x87Var2 = s87Var.K;
                    frameLayout.setVisibility((!d87Var.n || d87Var.o) ? 0 : 8);
                    x87Var2.setVisibility(d87Var.p ? 4 : 0);
                    x87Var.setVisibility(d87Var.p ? 0 : 4);
                    frameLayout.animate().alpha(d87Var.o ? 1.0f : 0.5f).start();
                    x87Var2.a(d87Var.q, true);
                    x87Var.a(d87Var.q, true);
                    s87Var.I.a(!d87Var.r, true);
                    s87Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(z77 z77Var, u77 u77Var, long j, nu1 nu1Var) {
        z77 z77Var2;
        nu1 nu1Var2;
        b87 b87Var;
        int i;
        if (this.i || z77Var == null || (i = z77Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            z77Var2 = null;
            nu1Var2 = null;
        } else {
            z77Var2 = z77Var;
            nu1Var2 = nu1Var;
        }
        this.u = z77Var2 != null && (z77Var2.g5() || z77Var2.t4() || z77Var2.D == 30);
        if (z77Var2 == null && nu1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (u77Var != null) {
            b87Var = new b87(this, null, 1, u77Var.d, j, null);
            this.a = b87Var;
        } else {
            z77 z77Var3 = z77Var2;
            if (z77Var3 == null) {
                z77Var3 = nu1Var2.a;
            }
            b87Var = new b87(this, null, 1, zo6.t(z77Var3), j, null);
            this.a = b87Var;
        }
        if (b87Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = nu1Var2;
        if (nu1Var2 != null) {
            this.e = nu1Var2.b;
            this.f = nu1Var2.c;
        }
    }
}

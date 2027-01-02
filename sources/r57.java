// default package

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r57 {
    public p57 a;
    public p57 b;
    public p57 c;
    public bu1 d;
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
    public xcd v;
    public URLSpan w;
    public hs1 x;

    public r57(boolean z, boolean z2, boolean z3) {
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

    public final void b(n57 n57Var) {
        xcd xcdVar;
        this.w = null;
        if (n57Var != null) {
            CharSequence charSequence = n57Var.v;
            if (!(charSequence instanceof Spanned) || (xcdVar = this.v) == null || xcdVar.url == null) {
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
        p57 p57Var = this.b;
        if (p57Var != null && (arrayList3 = p57Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        p57 p57Var2 = this.a;
        if (p57Var2 != null && (arrayList2 = p57Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        p57 p57Var3 = this.c;
        return p57Var3 == null || (arrayList = p57Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        cec cecVar;
        this.g = false;
        this.h = false;
        this.i = pth.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            n57 n57Var = (n57) arrayList.get(i);
            if (!TextUtils.isEmpty(n57Var.z)) {
                this.g = true;
            }
            if (!this.i && (cecVar = n57Var.k.fwd_from) != null && cecVar.from_id == null && !arrayList2.contains(cecVar.from_name)) {
                arrayList2.add(cecVar.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        p57 p57Var = this.b;
        p57 p57Var2 = new p57(this, bool, 0, arrayList, j, p57Var != null ? p57Var.g : null);
        this.b = p57Var2;
        if (p57Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            n57 n57Var2 = (n57) arrayList.get(i2);
            if (n57Var2.D3()) {
                j2 = n57Var2.k.from_id.user_id;
            } else {
                jlb O0 = rd7.w1(n57Var2.K1).O0(Long.valueOf(n57Var2.k.peer_id.channel_id));
                j2 = -((lc2.T(O0) && O0.megagroup && n57Var2.y3()) ? n57Var2.k.fwd_from.from_id.channel_id : n57Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, xcd xcdVar, CharSequence charSequence, n57 n57Var, bu1 bu1Var, n57 n57Var2) {
        fec fecVar;
        a9c a9cVar;
        fec fecVar2;
        a9c a9cVar2;
        this.o = false;
        this.p = false;
        this.n = true;
        boolean z = this.v != xcdVar;
        this.v = xcdVar;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            CharSequence charSequence2 = charSequence == null ? "" : charSequence;
            p57 p57Var = this.c;
            boolean z2 = p57Var == null || z;
            if (p57Var == null && n57Var2 != null && (a9cVar2 = n57Var2.k) != null) {
                this.r = a9cVar2.invert_media;
                fec fecVar3 = a9cVar2.media;
                if (fecVar3 != null && fecVar3.force_small_media) {
                    this.q = true;
                }
            }
            lgc lgcVar = new lgc();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(pm.q1(charSequence2))};
            umc umcVar = new umc();
            lgcVar.peer_id = umcVar;
            umcVar.user_id = yhf.h(i).e();
            umc umcVar2 = new umc();
            lgcVar.from_id = umcVar2;
            umcVar2.user_id = yhf.h(i).e();
            lgcVar.entities = ut6.e0(i).Z(charSequenceArr, true, true);
            lgcVar.message = charSequenceArr[0].toString();
            lgcVar.invert_media = this.r;
            if (xcdVar != null) {
                lgcVar.flags |= 512;
                ifc ifcVar = new ifc();
                lgcVar.media = ifcVar;
                ifcVar.webpage = xcdVar;
                boolean z3 = this.q;
                ifcVar.force_large_media = !z3;
                ifcVar.force_small_media = z3;
                this.o = xcdVar.photo != null;
                this.p = n57.Y4(xcdVar.document);
            } else {
                this.o = false;
            }
            lgcVar.out = true;
            lgcVar.unread = false;
            if (n57Var != null) {
                lgcVar.replyMessage = n57Var.k;
                bgc bgcVar = new bgc();
                lgcVar.reply_to = bgcVar;
                if (bu1Var != null) {
                    bgcVar.quote_text = bu1Var.i;
                    int i2 = bgcVar.flags;
                    bgcVar.flags = i2 | 64;
                    ArrayList<wcc> arrayList = bu1Var.j;
                    bgcVar.quote_entities = arrayList;
                    if (arrayList != null) {
                        bgcVar.flags = i2 | jq7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            n57 n57Var3 = new n57(i, lgcVar, true, false);
            p57 p57Var2 = new p57(this, bool, 2, tm6.u(n57Var3), n57.E0(n57Var3.k), null);
            this.c = p57Var2;
            if (p57Var2.e.isEmpty()) {
                this.c = null;
            } else {
                n57 n57Var4 = (n57) this.c.e.get(0);
                CharSequence charSequence3 = n57Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = n57Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) n57Var4.v).getSpans(0, n57Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = n57Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !n57Var4.G0 && !n57Var4.P2 && (n57.s1(n57Var4.k) instanceof ifc) && (n57.s1(n57Var4.k).webpage instanceof hdd);
                xcd xcdVar2 = z4 ? n57.s1(n57Var4.k).webpage : null;
                String str = xcdVar2 != null ? xcdVar2.type : null;
                this.o = z4 && !n57Var4.J3() && xcdVar2 != null && (xcdVar2.photo != null || n57.Y4(xcdVar2.document)) && !((TextUtils.isEmpty(xcdVar2.description) && TextUtils.isEmpty(xcdVar2.title)) || n57Var4.E4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && n57Var2 != null && (a9cVar = n57Var2.k) != null && (fecVar2 = a9cVar.media) != null) {
                    this.q = fecVar2.force_small_media || (n57Var4.O3() && !n57Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = n57Var4.O3();
                }
                a9c a9cVar3 = n57Var4.k;
                if (a9cVar3 != null && (fecVar = a9cVar3.media) != null) {
                    boolean z5 = this.q;
                    fecVar.force_large_media = !z5;
                    fecVar.force_small_media = z5;
                }
            }
        }
        hs1 hs1Var = this.x;
        if (hs1Var == null) {
            return;
        }
        r57 r57Var = hs1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = hs1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                f67 f67Var = (f67) view;
                FrameLayout frameLayout = f67Var.J;
                if (f67Var.a == 2) {
                    j67 j67Var = f67Var.L;
                    j67 j67Var2 = f67Var.K;
                    frameLayout.setVisibility((!r57Var.n || r57Var.o) ? 0 : 8);
                    j67Var2.setVisibility(r57Var.p ? 4 : 0);
                    j67Var.setVisibility(r57Var.p ? 0 : 4);
                    frameLayout.animate().alpha(r57Var.o ? 1.0f : 0.5f).start();
                    j67Var2.a(r57Var.q, true);
                    j67Var.a(r57Var.q, true);
                    f67Var.I.a(!r57Var.r, true);
                    f67Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(n57 n57Var, i57 i57Var, long j, bu1 bu1Var) {
        n57 n57Var2;
        bu1 bu1Var2;
        p57 p57Var;
        int i;
        if (this.i || n57Var == null || (i = n57Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            n57Var2 = null;
            bu1Var2 = null;
        } else {
            n57Var2 = n57Var;
            bu1Var2 = bu1Var;
        }
        this.u = n57Var2 != null && (n57Var2.g5() || n57Var2.t4() || n57Var2.D == 30);
        if (n57Var2 == null && bu1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (i57Var != null) {
            p57Var = new p57(this, null, 1, i57Var.d, j, null);
            this.a = p57Var;
        } else {
            n57 n57Var3 = n57Var2;
            if (n57Var3 == null) {
                n57Var3 = bu1Var2.a;
            }
            p57Var = new p57(this, null, 1, tm6.u(n57Var3), j, null);
            this.a = p57Var;
        }
        if (p57Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = bu1Var2;
        if (bu1Var2 != null) {
            this.e = bu1Var2.b;
            this.f = bu1Var2.c;
        }
    }
}

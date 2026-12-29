// default package

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hc7 {
    public fc7 a;
    public fc7 b;
    public fc7 c;
    public pv1 d;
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
    public d5d v;
    public URLSpan w;
    public ot1 x;

    public hc7(boolean z, boolean z2, boolean z3) {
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

    public final void b(dc7 dc7Var) {
        d5d d5dVar;
        this.w = null;
        if (dc7Var != null) {
            CharSequence charSequence = dc7Var.v;
            if (!(charSequence instanceof Spanned) || (d5dVar = this.v) == null || d5dVar.url == null) {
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
        fc7 fc7Var = this.b;
        if (fc7Var != null && (arrayList3 = fc7Var.e) != null && !arrayList3.isEmpty()) {
            return false;
        }
        fc7 fc7Var2 = this.a;
        if (fc7Var2 != null && (arrayList2 = fc7Var2.e) != null && !arrayList2.isEmpty()) {
            return false;
        }
        fc7 fc7Var3 = this.c;
        return fc7Var3 == null || (arrayList = fc7Var3.e) == null || arrayList.isEmpty();
    }

    public final void d(ArrayList arrayList, long j) {
        long j2;
        zhc zhcVar;
        this.g = false;
        this.h = false;
        this.i = gj3.B(j);
        this.j = false;
        if (arrayList == null) {
            this.b = null;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            dc7 dc7Var = (dc7) arrayList.get(i);
            if (!TextUtils.isEmpty(dc7Var.z)) {
                this.g = true;
            }
            if (!this.i && (zhcVar = dc7Var.k.fwd_from) != null && zhcVar.from_id == null && !arrayList2.contains(zhcVar.from_name)) {
                arrayList2.add(zhcVar.from_name);
            }
        }
        Boolean bool = Boolean.TRUE;
        fc7 fc7Var = this.b;
        fc7 fc7Var2 = new fc7(this, bool, 0, arrayList, j, fc7Var != null ? fc7Var.g : null);
        this.b = fc7Var2;
        if (fc7Var2.e.isEmpty()) {
            this.b = null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            dc7 dc7Var2 = (dc7) arrayList.get(i2);
            if (dc7Var2.D3()) {
                j2 = dc7Var2.k.from_id.user_id;
            } else {
                bxb O0 = mk7.w1(dc7Var2.K1).O0(Long.valueOf(dc7Var2.k.peer_id.channel_id));
                j2 = -((qe2.T(O0) && O0.megagroup && dc7Var2.y3()) ? dc7Var2.k.fwd_from.from_id.channel_id : dc7Var2.k.peer_id.channel_id);
            }
            if (!arrayList3.contains(Long.valueOf(j2))) {
                arrayList3.add(Long.valueOf(j2));
            }
        }
        if (arrayList2.size() + arrayList3.size() > 1) {
            this.j = true;
        }
    }

    public final void e(int i, d5d d5dVar, CharSequence charSequence, dc7 dc7Var, pv1 pv1Var, dc7 dc7Var2) {
        TLRPC.MessageMedia messageMedia;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Message message2;
        this.o = false;
        this.p = false;
        this.n = true;
        boolean z = this.v != d5dVar;
        this.v = d5dVar;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            CharSequence charSequence2 = charSequence == null ? "" : charSequence;
            fc7 fc7Var = this.c;
            boolean z2 = fc7Var == null || z;
            if (fc7Var == null && dc7Var2 != null && (message2 = dc7Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(nm.q1(charSequence2))};
            llc llcVar = new llc();
            tL_message.peer_id = llcVar;
            llcVar.user_id = t9f.h(i).e();
            llc llcVar2 = new llc();
            tL_message.from_id = llcVar2;
            llcVar2.user_id = t9f.h(i).e();
            tL_message.entities = zz6.e0(i).Z(charSequenceArr, true, true);
            tL_message.message = charSequenceArr[0].toString();
            tL_message.invert_media = this.r;
            if (d5dVar != null) {
                tL_message.flags |= 512;
                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                tL_message.media = tL_messageMediaWebPage;
                tL_messageMediaWebPage.webpage = d5dVar;
                boolean z3 = this.q;
                tL_messageMediaWebPage.force_large_media = !z3;
                tL_messageMediaWebPage.force_small_media = z3;
                this.o = d5dVar.photo != null;
                this.p = dc7.Y4(d5dVar.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (dc7Var != null) {
                tL_message.replyMessage = dc7Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (pv1Var != null) {
                    tL_messageReplyHeader.quote_text = pv1Var.i;
                    int i2 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i2 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = pv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i2 | ex7.V2;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            dc7 dc7Var3 = new dc7(i, tL_message, true, false);
            fc7 fc7Var2 = new fc7(this, bool, 2, zt6.t(dc7Var3), dc7.E0(dc7Var3.k), null);
            this.c = fc7Var2;
            if (fc7Var2.e.isEmpty()) {
                this.c = null;
            } else {
                dc7 dc7Var4 = (dc7) this.c.e.get(0);
                CharSequence charSequence3 = dc7Var4.v;
                if (!(charSequence3 instanceof Spanned) || TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = dc7Var4.z;
                    if ((charSequence4 instanceof Spanned) && !TextUtils.isEmpty(charSequence4)) {
                        URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) dc7Var4.v).getSpans(0, dc7Var4.z.length(), URLSpan.class);
                        this.n = uRLSpanArr == null || uRLSpanArr.length <= 1;
                    }
                } else {
                    CharSequence charSequence5 = dc7Var4.v;
                    URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) charSequence5).getSpans(0, charSequence5.length(), URLSpan.class);
                    this.n = uRLSpanArr2 == null || uRLSpanArr2.length <= 1;
                }
                boolean z4 = !dc7Var4.G0 && !dc7Var4.P2 && (dc7.s1(dc7Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (dc7.s1(dc7Var4.k).webpage instanceof e5d);
                d5d d5dVar2 = z4 ? dc7.s1(dc7Var4.k).webpage : null;
                String str = d5dVar2 != null ? d5dVar2.type : null;
                this.o = z4 && !dc7Var4.J3() && d5dVar2 != null && (d5dVar2.photo != null || dc7.Y4(d5dVar2.document)) && !((TextUtils.isEmpty(d5dVar2.description) && TextUtils.isEmpty(d5dVar2.title)) || dc7Var4.E4() || "telegram_megagroup".equals(str) || "telegram_background".equals(str) || "telegram_voicechat".equals(str) || "telegram_videochat".equals(str) || "telegram_livestream".equals(str) || "telegram_user".equals(str) || "telegram_story".equals(str) || "telegram_channel_boost".equals(str) || "telegram_group_boost".equals(str) || "telegram_chat".equals(str));
                if (z2 && dc7Var2 != null && (message = dc7Var2.k) != null && (messageMedia2 = message.media) != null) {
                    this.q = messageMedia2.force_small_media || (dc7Var4.O3() && !dc7Var2.k.media.force_large_media);
                } else if (z2) {
                    this.q = dc7Var4.O3();
                }
                TLRPC.Message message3 = dc7Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z5 = this.q;
                    messageMedia.force_large_media = !z5;
                    messageMedia.force_small_media = z5;
                }
            }
        }
        ot1 ot1Var = this.x;
        if (ot1Var == null) {
            return;
        }
        hc7 hc7Var = ot1Var.d;
        int i3 = 0;
        while (true) {
            View[] viewArr = ot1Var.f.e;
            if (i3 >= viewArr.length) {
                return;
            }
            View view = viewArr[i3];
            if (view != null) {
                wc7 wc7Var = (wc7) view;
                FrameLayout frameLayout = wc7Var.J;
                if (wc7Var.a == 2) {
                    bd7 bd7Var = wc7Var.L;
                    bd7 bd7Var2 = wc7Var.K;
                    frameLayout.setVisibility((!hc7Var.n || hc7Var.o) ? 0 : 8);
                    bd7Var2.setVisibility(hc7Var.p ? 4 : 0);
                    bd7Var.setVisibility(hc7Var.p ? 0 : 4);
                    frameLayout.animate().alpha(hc7Var.o ? 1.0f : 0.5f).start();
                    bd7Var2.a(hc7Var.q, true);
                    bd7Var.a(hc7Var.q, true);
                    wc7Var.I.a(!hc7Var.r, true);
                    wc7Var.i();
                }
            }
            i3++;
        }
    }

    public final void f(dc7 dc7Var, xb7 xb7Var, long j, pv1 pv1Var) {
        dc7 dc7Var2;
        pv1 pv1Var2;
        fc7 fc7Var;
        int i;
        if (this.i || dc7Var == null || (i = dc7Var.D) == 10 || i == 11 || i == 22 || i == 21 || i == 18 || i == 25 || i == 16) {
            dc7Var2 = null;
            pv1Var2 = null;
        } else {
            dc7Var2 = dc7Var;
            pv1Var2 = pv1Var;
        }
        this.u = dc7Var2 != null && (dc7Var2.g5() || dc7Var2.t4() || dc7Var2.D == 30);
        if (dc7Var2 == null && pv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (xb7Var != null) {
            fc7Var = new fc7(this, null, 1, xb7Var.d, j, null);
            this.a = fc7Var;
        } else {
            dc7 dc7Var3 = dc7Var2;
            if (dc7Var3 == null) {
                dc7Var3 = pv1Var2.a;
            }
            fc7Var = new fc7(this, null, 1, zt6.t(dc7Var3), j, null);
            this.a = fc7Var;
        }
        if (fc7Var.e.isEmpty()) {
            this.a = null;
            return;
        }
        this.d = pv1Var2;
        if (pv1Var2 != null) {
            this.e = pv1Var2.b;
            this.f = pv1Var2.c;
        }
    }
}

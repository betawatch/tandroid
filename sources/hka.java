// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hka extends FrameLayout implements as7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public d1a H;
    public gka I;
    public final dy3[] a;
    public byte b;
    public int c;
    public long d;
    public ArrayList e;
    public final ArrayList f;
    public boolean h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final HashMap w;
    public TLRPC.WebPage x;
    public int y;

    public hka(Activity activity, stb stbVar) {
        super(activity);
        this.a = new dy3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            dy3[] dy3VarArr = this.a;
            if (i >= dy3VarArr.length) {
                dy3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                dy3VarArr[i] = new dy3(this, activity, stbVar);
                addView(this.a[i], sye.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(dy3 dy3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) dy3Var.c;
        bf0 bf0Var = (bf0) dy3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) dy3Var.c).setVisibility(0);
        ((FrameLayout) dy3Var.h).setVisibility(8);
        ((ImageView) dy3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((ura) dy3Var.d).l(str2, false);
        String str3 = webPage.title;
        if (str3 == null || webPage.site_name == null) {
            str3 = webPage.description;
        }
        if (str3 == null) {
            String str4 = webPage.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((ura) dy3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = qe4.x(photo.sizes, es7.q5, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(webPage.photo.sizes, pl.M(40.0f), false, null, false);
            if (x != null) {
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.i(1, 0L, er5.f(x, webPage.photo), er5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                bf0Var.setVisibility(0);
            } else {
                bf0Var.setVisibility(8);
            }
        } else {
            bf0Var.setVisibility(8);
        }
        ((LinearLayout) dy3Var.b).setClickable(false);
    }

    public static void b(bf0 bf0Var, ms6 ms6Var) {
        if (ms6Var == null) {
            bf0Var.setVisibility(8);
            return;
        }
        int i = ms6Var.C;
        bf0Var.setVisibility(0);
        bf0Var.r();
        String str = ms6Var.c;
        if (str != null) {
            bf0Var.p(str, null, null);
            return;
        }
        if (ms6Var.I == null) {
            bf0Var.setImageDrawable(null);
            return;
        }
        if (ms6Var.b) {
            StringBuilder l = ep9.l(i, "vthumb://", ":");
            l.append(ms6Var.I);
            bf0Var.p(l.toString(), null, null);
        } else {
            bf0Var.s(ms6Var.J, ms6Var.K, true);
            bf0Var.p("thumb://" + i + ":" + ms6Var.I, null, null);
        }
    }

    public final String c(dy3 dy3Var) {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == this.d) {
                sb.append(qf6.M0(2131745614, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? vh3.k(i2, longValue) : vh3.r(i2, longValue));
            }
        }
        String a0 = qf6.a0(null, null, 2131745152, sb.toString());
        ura uraVar = (ura) dy3Var.e;
        return (arrayList.size() > 2 || uraVar.getPaint().measureText(a0) > ((float) (uraVar.getMeasuredWidth() <= 0 ? pl.q.x - pl.M(140.0f) : uraVar.getMeasuredWidth()))) ? qf6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.w0 && this.x != null && i2 == this.c) {
            bm6 bm6Var = (bm6) objArr[0];
            for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) bm6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            gka gkaVar = this.I;
                            if (gkaVar != null) {
                                ((xi3) gkaVar).f(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (webPage instanceof TLRPC.TL_webPage) {
                        this.x = webPage;
                        ArrayList arrayList = this.s;
                        String str = arrayList.isEmpty() ? "" : TextUtils.join(" ", arrayList).toString();
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, webPage);
                        }
                        a(this.a[0], webPage, str);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(CharSequence charSequence, boolean z) {
        ArrayList arrayList;
        gka gkaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = pl.S.matcher(charSequence);
                arrayList = null;
                while (matcher.find()) {
                    try {
                        if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
            ArrayList arrayList2 = this.s;
            if (!z) {
                if (arrayList != null) {
                    if (arrayList.size() == arrayList2.size()) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            if (TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) arrayList2.get(i))) {
                            }
                        }
                        z2 = true;
                    }
                    z2 = false;
                    break;
                }
                z2 = arrayList2.isEmpty();
                if (z2) {
                    return;
                }
            }
            arrayList2.clear();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                if (!arrayList.isEmpty()) {
                    String str = TextUtils.join(" ", arrayList).toString();
                    if (!this.n) {
                        String str2 = this.r;
                        if (str2 != null && str2.equals(str)) {
                            return;
                        }
                        this.n = true;
                        this.r = null;
                    }
                    byte b = this.b;
                    boolean z3 = (b == 2 || b == 0) ? false : true;
                    if (b != 2) {
                        this.b = (byte) 2;
                    }
                    if (z3) {
                        k();
                    }
                    TLRPC.WebPage webPage = (TLRPC.WebPage) this.w.get(str);
                    dy3[] dy3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(dy3VarArr[0], webPage, str);
                    } else {
                        dy3 dy3Var = dy3VarArr[0];
                        ((ImageView) dy3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) dy3Var.c).setVisibility(0);
                        ((FrameLayout) dy3Var.h).setVisibility(8);
                        ((bf0) dy3Var.r).setVisibility(8);
                        ((ImageView) dy3Var.s).setVisibility(0);
                        ((ura) dy3Var.d).l(qf6.M0(2131750424, null), false);
                        ((ura) dy3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) dy3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new mf7((Object) this, i2, (Object) str, (byte) 12));
                        }
                    }
                    dy3 dy3Var2 = dy3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((ura) dy3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (gkaVar = this.I) == null) {
                        return;
                    }
                    ((xi3) gkaVar).f(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                gka gkaVar2 = this.I;
                if (gkaVar2 != null) {
                    ((xi3) gkaVar2).f(0);
                    return;
                }
                return;
            }
            return;
        }
        arrayList = null;
        ArrayList arrayList22 = this.s;
        if (!z) {
        }
        arrayList22.clear();
        if (arrayList != null) {
        }
        d();
        this.x = null;
        if (this.b == 0) {
        }
    }

    public final bf0 f(int i) {
        bf0[] bf0VarArr;
        if (this.b != 1 || (bf0VarArr = (bf0[]) this.a[0].n) == null || i < 0 || i >= bf0VarArr.length || bf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return bf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = ygc.h(k5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public TLRPC.WebPage getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = es7.w0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                es7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            es7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            es7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        gka gkaVar;
        h(i);
        this.d = ygc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        this.x = null;
        d();
        this.s.clear();
        byte b = this.b;
        boolean z = (b == 1 || b == 0) ? false : true;
        this.b = (byte) 1;
        if (z) {
            k();
        }
        dy3[] dy3VarArr = this.a;
        dy3 dy3Var = dy3VarArr[0];
        ImageView imageView = (ImageView) dy3Var.c;
        ura uraVar = (ura) dy3Var.e;
        bf0[] bf0VarArr = (bf0[]) dy3Var.n;
        ura uraVar2 = (ura) dy3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) dy3Var.c).setVisibility(0);
        ((bf0) dy3Var.r).setVisibility(8);
        ((FrameLayout) dy3Var.h).setVisibility(0);
        ((ImageView) dy3Var.s).setVisibility(8);
        ((LinearLayout) dy3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            uraVar2.l("", false);
            uraVar.l("", false);
            for (bf0 bf0Var : bf0VarArr) {
                bf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((ms6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                uraVar2.l(qf6.M0(((ms6) arrayList2.get(0)).b ? 2131745146 : 2131745157, null), false);
            } else if (i2 == 0) {
                uraVar2.l(qf6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                uraVar2.l(qf6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                uraVar2.l(qf6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            uraVar.l(c(dy3Var), false);
            b(bf0VarArr[0], arrayList2.size() > 0 ? (ms6) arrayList2.get(0) : null);
            b(bf0VarArr[1], arrayList2.size() > 1 ? (ms6) arrayList2.get(1) : null);
            b(bf0VarArr[2], arrayList2.size() > 2 ? (ms6) arrayList2.get(2) : null);
        }
        dy3 dy3Var2 = dy3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((ura) dy3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (gkaVar = this.I) == null) {
            return;
        }
        ((xi3) gkaVar).f(b2);
    }

    public final void j() {
        d1a d1aVar = this.H;
        if (d1aVar != null) {
            pl.r(d1aVar);
            this.H = null;
        }
        this.F = false;
        for (dy3 dy3Var : this.a) {
            ura uraVar = (ura) dy3Var.e;
            uraVar.setAlpha(1.0f);
            uraVar.setScaleX(1.0f);
            uraVar.setScaleY(1.0f);
            ((ura) dy3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        dy3[] dy3VarArr = this.a;
        dy3 dy3Var = dy3VarArr[0];
        dy3 dy3Var2 = dy3VarArr[1];
        dy3VarArr[0] = dy3Var2;
        dy3VarArr[1] = dy3Var;
        dy3Var2.getClass();
        dy3VarArr[0].setVisibility(0);
        dy3VarArr[0].setScaleX(0.8f);
        dy3VarArr[0].setScaleY(0.8f);
        dy3VarArr[0].setAlpha(0.0f);
        dy3VarArr[0].setTranslationY(pl.M(20.0f));
        ViewPropertyAnimator translationY = dy3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        k63 k63Var = k63.h;
        op8.t(translationY, k63Var, 320L);
        dy3 dy3Var3 = dy3VarArr[1];
        dy3Var3.getClass();
        dy3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pl.M(20.0f)).setInterpolator(k63Var).setDuration(320L).withEndAction(new d1a(dy3Var3, (byte) 24)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.c).b(this, es7.w0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.c).n(this, es7.w0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (dy3 dy3Var : this.a) {
            ((LinearLayout) dy3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(gka gkaVar) {
        this.I = gkaVar;
    }
}

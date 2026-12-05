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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nla extends FrameLayout implements nt7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public ax9 H;
    public mla I;
    public final ey3[] a;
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

    public nla(Activity activity, hvb hvbVar) {
        super(activity);
        this.a = new ey3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            ey3[] ey3VarArr = this.a;
            if (i >= ey3VarArr.length) {
                ey3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                ey3VarArr[i] = new ey3(this, activity, hvbVar);
                addView(this.a[i], j0f.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(ey3 ey3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) ey3Var.c;
        bf0 bf0Var = (bf0) ey3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) ey3Var.c).setVisibility(0);
        ((FrameLayout) ey3Var.h).setVisibility(8);
        ((ImageView) ey3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((gta) ey3Var.d).l(str2, false);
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
        ((gta) ey3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = ze4.x(photo.sizes, rt7.q5, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(webPage.photo.sizes, pl.M(40.0f), false, null, false);
            if (x != null) {
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.h(1, 0L, lr5.f(x, webPage.photo), lr5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                bf0Var.setVisibility(0);
            } else {
                bf0Var.setVisibility(8);
            }
        } else {
            bf0Var.setVisibility(8);
        }
        ((LinearLayout) ey3Var.b).setClickable(false);
    }

    public static void b(bf0 bf0Var, ws6 ws6Var) {
        if (ws6Var == null) {
            bf0Var.setVisibility(8);
            return;
        }
        int i = ws6Var.C;
        bf0Var.setVisibility(0);
        bf0Var.r();
        String str = ws6Var.c;
        if (str != null) {
            bf0Var.p(str, null, null);
            return;
        }
        if (ws6Var.I == null) {
            bf0Var.setImageDrawable(null);
            return;
        }
        if (ws6Var.b) {
            StringBuilder l = io9.l(i, "vthumb://", ":");
            l.append(ws6Var.I);
            bf0Var.p(l.toString(), null, null);
        } else {
            bf0Var.s(ws6Var.J, ws6Var.K, true);
            bf0Var.p("thumb://" + i + ":" + ws6Var.I, null, null);
        }
    }

    public final String c(ey3 ey3Var) {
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
                sb.append(ag6.M0(2131745573, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? uh3.k(i2, longValue) : uh3.r(i2, longValue));
            }
        }
        String a0 = ag6.a0(null, null, 2131745111, sb.toString());
        gta gtaVar = (gta) ey3Var.e;
        return (arrayList.size() > 2 || gtaVar.getPaint().measureText(a0) > ((float) (gtaVar.getMeasuredWidth() <= 0 ? pl.q.x - pl.M(140.0f) : gtaVar.getMeasuredWidth()))) ? ag6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.y0 && this.x != null && i2 == this.c) {
            lm6 lm6Var = (lm6) objArr[0];
            for (int i3 = 0; i3 < lm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) lm6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            mla mlaVar = this.I;
                            if (mlaVar != null) {
                                ((wi3) mlaVar).h(0);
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
        mla mlaVar;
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
                    ey3[] ey3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(ey3VarArr[0], webPage, str);
                    } else {
                        ey3 ey3Var = ey3VarArr[0];
                        ((ImageView) ey3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) ey3Var.c).setVisibility(0);
                        ((FrameLayout) ey3Var.h).setVisibility(8);
                        ((bf0) ey3Var.r).setVisibility(8);
                        ((ImageView) ey3Var.s).setVisibility(0);
                        ((gta) ey3Var.d).l(ag6.M0(2131750424, null), false);
                        ((gta) ey3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) ey3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new vf7((Object) this, i2, (Object) str, (byte) 12));
                        }
                    }
                    ey3 ey3Var2 = ey3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((gta) ey3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (mlaVar = this.I) == null) {
                        return;
                    }
                    ((wi3) mlaVar).h(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                mla mlaVar2 = this.I;
                if (mlaVar2 != null) {
                    ((wi3) mlaVar2).h(0);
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
        this.d = nic.h(k5.a(i).a).e();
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
        int i3 = rt7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                rt7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            rt7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            rt7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        mla mlaVar;
        h(i);
        this.d = nic.h(k5.a(i).a).e();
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
        ey3[] ey3VarArr = this.a;
        ey3 ey3Var = ey3VarArr[0];
        ImageView imageView = (ImageView) ey3Var.c;
        gta gtaVar = (gta) ey3Var.e;
        bf0[] bf0VarArr = (bf0[]) ey3Var.n;
        gta gtaVar2 = (gta) ey3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) ey3Var.c).setVisibility(0);
        ((bf0) ey3Var.r).setVisibility(8);
        ((FrameLayout) ey3Var.h).setVisibility(0);
        ((ImageView) ey3Var.s).setVisibility(8);
        ((LinearLayout) ey3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            gtaVar2.l("", false);
            gtaVar.l("", false);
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
                if (((ws6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                gtaVar2.l(ag6.M0(((ws6) arrayList2.get(0)).b ? 2131745105 : 2131745116, null), false);
            } else if (i2 == 0) {
                gtaVar2.l(ag6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                gtaVar2.l(ag6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                gtaVar2.l(ag6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            gtaVar.l(c(ey3Var), false);
            b(bf0VarArr[0], arrayList2.size() > 0 ? (ws6) arrayList2.get(0) : null);
            b(bf0VarArr[1], arrayList2.size() > 1 ? (ws6) arrayList2.get(1) : null);
            b(bf0VarArr[2], arrayList2.size() > 2 ? (ws6) arrayList2.get(2) : null);
        }
        ey3 ey3Var2 = ey3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((gta) ey3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (mlaVar = this.I) == null) {
            return;
        }
        ((wi3) mlaVar).h(b2);
    }

    public final void j() {
        ax9 ax9Var = this.H;
        if (ax9Var != null) {
            pl.r(ax9Var);
            this.H = null;
        }
        this.F = false;
        for (ey3 ey3Var : this.a) {
            gta gtaVar = (gta) ey3Var.e;
            gtaVar.setAlpha(1.0f);
            gtaVar.setScaleX(1.0f);
            gtaVar.setScaleY(1.0f);
            ((gta) ey3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        ey3[] ey3VarArr = this.a;
        ey3 ey3Var = ey3VarArr[0];
        ey3 ey3Var2 = ey3VarArr[1];
        ey3VarArr[0] = ey3Var2;
        ey3VarArr[1] = ey3Var;
        ey3Var2.getClass();
        ey3VarArr[0].setVisibility(0);
        ey3VarArr[0].setScaleX(0.8f);
        ey3VarArr[0].setScaleY(0.8f);
        ey3VarArr[0].setAlpha(0.0f);
        ey3VarArr[0].setTranslationY(pl.M(20.0f));
        ViewPropertyAnimator translationY = ey3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        j63 j63Var = j63.h;
        xq8.t(translationY, j63Var, 320L);
        ey3 ey3Var3 = ey3VarArr[1];
        ey3Var3.getClass();
        ey3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pl.M(20.0f)).setInterpolator(j63Var).setDuration(320L).withEndAction(new ax9(ey3Var3, (byte) 28)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.c).b(this, rt7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.c).n(this, rt7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (ey3 ey3Var : this.a) {
            ((LinearLayout) ey3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(mla mlaVar) {
        this.I = mlaVar;
    }
}

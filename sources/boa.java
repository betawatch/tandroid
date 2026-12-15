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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class boa extends FrameLayout implements nv7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public zea H;
    public aoa I;
    public final az3[] a;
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

    public boa(Activity activity, yxb yxbVar) {
        super(activity);
        this.a = new az3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            az3[] az3VarArr = this.a;
            if (i >= az3VarArr.length) {
                az3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                az3VarArr[i] = new az3(this, activity, yxbVar);
                addView(this.a[i], h3f.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(az3 az3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) az3Var.c;
        mf0 mf0Var = (mf0) az3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) az3Var.c).setVisibility(0);
        ((FrameLayout) az3Var.h).setVisibility(8);
        ((ImageView) az3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((vva) az3Var.d).l(str2, false);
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
        ((vva) az3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = wf4.x(photo.sizes, rv7.q5, false, null, false);
            TLRPC.PhotoSize x2 = wf4.x(webPage.photo.sizes, bm.M(40.0f), false, null, false);
            if (x != null) {
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.h(1, 0L, st5.f(x, webPage.photo), st5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                mf0Var.setVisibility(0);
            } else {
                mf0Var.setVisibility(8);
            }
        } else {
            mf0Var.setVisibility(8);
        }
        ((LinearLayout) az3Var.b).setClickable(false);
    }

    public static void b(mf0 mf0Var, tu6 tu6Var) {
        if (tu6Var == null) {
            mf0Var.setVisibility(8);
            return;
        }
        int i = tu6Var.C;
        mf0Var.setVisibility(0);
        mf0Var.r();
        String str = tu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, null);
            return;
        }
        if (tu6Var.I == null) {
            mf0Var.setImageDrawable(null);
            return;
        }
        if (tu6Var.b) {
            StringBuilder l = ps9.l(i, "vthumb://", ":");
            l.append(tu6Var.I);
            mf0Var.p(l.toString(), null, null);
        } else {
            mf0Var.s(tu6Var.J, tu6Var.K, true);
            mf0Var.p("thumb://" + i + ":" + tu6Var.I, null, null);
        }
    }

    public final String c(az3 az3Var) {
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
                sb.append(hi6.M0(2131745541, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? si3.k(i2, longValue) : si3.r(i2, longValue));
            }
        }
        String a0 = hi6.a0(null, null, 2131745073, sb.toString());
        vva vvaVar = (vva) az3Var.e;
        return (arrayList.size() > 2 || vvaVar.getPaint().measureText(a0) > ((float) (vvaVar.getMeasuredWidth() <= 0 ? bm.q.x - bm.M(140.0f) : vvaVar.getMeasuredWidth()))) ? hi6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.y0 && this.x != null && i2 == this.c) {
            to6 to6Var = (to6) objArr[0];
            for (int i3 = 0; i3 < to6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) to6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            aoa aoaVar = this.I;
                            if (aoaVar != null) {
                                ((tj3) aoaVar).f(0);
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
        aoa aoaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = bm.S.matcher(charSequence);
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
                    az3[] az3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(az3VarArr[0], webPage, str);
                    } else {
                        az3 az3Var = az3VarArr[0];
                        ((ImageView) az3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) az3Var.c).setVisibility(0);
                        ((FrameLayout) az3Var.h).setVisibility(8);
                        ((mf0) az3Var.r).setVisibility(8);
                        ((ImageView) az3Var.s).setVisibility(0);
                        ((vva) az3Var.d).l(hi6.M0(2131750422, null), false);
                        ((vva) az3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) az3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new wh7((Object) this, i2, (Object) str, (byte) 14));
                        }
                    }
                    az3 az3Var2 = az3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((vva) az3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (aoaVar = this.I) == null) {
                        return;
                    }
                    ((tj3) aoaVar).f(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                aoa aoaVar2 = this.I;
                if (aoaVar2 != null) {
                    ((tj3) aoaVar2).f(0);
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

    public final mf0 f(int i) {
        mf0[] mf0VarArr;
        if (this.b != 1 || (mf0VarArr = (mf0[]) this.a[0].n) == null || i < 0 || i >= mf0VarArr.length || mf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return mf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = dlc.h(k5.a(i).a).e();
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
        int i3 = rv7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                rv7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            rv7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            rv7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        aoa aoaVar;
        h(i);
        this.d = dlc.h(k5.a(i).a).e();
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
        az3[] az3VarArr = this.a;
        az3 az3Var = az3VarArr[0];
        ImageView imageView = (ImageView) az3Var.c;
        vva vvaVar = (vva) az3Var.e;
        mf0[] mf0VarArr = (mf0[]) az3Var.n;
        vva vvaVar2 = (vva) az3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) az3Var.c).setVisibility(0);
        ((mf0) az3Var.r).setVisibility(8);
        ((FrameLayout) az3Var.h).setVisibility(0);
        ((ImageView) az3Var.s).setVisibility(8);
        ((LinearLayout) az3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            vvaVar2.l("", false);
            vvaVar.l("", false);
            for (mf0 mf0Var : mf0VarArr) {
                mf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((tu6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                vvaVar2.l(hi6.M0(((tu6) arrayList2.get(0)).b ? 2131745067 : 2131745078, null), false);
            } else if (i2 == 0) {
                vvaVar2.l(hi6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                vvaVar2.l(hi6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                vvaVar2.l(hi6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            vvaVar.l(c(az3Var), false);
            b(mf0VarArr[0], arrayList2.size() > 0 ? (tu6) arrayList2.get(0) : null);
            b(mf0VarArr[1], arrayList2.size() > 1 ? (tu6) arrayList2.get(1) : null);
            b(mf0VarArr[2], arrayList2.size() > 2 ? (tu6) arrayList2.get(2) : null);
        }
        az3 az3Var2 = az3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((vva) az3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (aoaVar = this.I) == null) {
            return;
        }
        ((tj3) aoaVar).f(b2);
    }

    public final void j() {
        zea zeaVar = this.H;
        if (zeaVar != null) {
            bm.r(zeaVar);
            this.H = null;
        }
        this.F = false;
        for (az3 az3Var : this.a) {
            vva vvaVar = (vva) az3Var.e;
            vvaVar.setAlpha(1.0f);
            vvaVar.setScaleX(1.0f);
            vvaVar.setScaleY(1.0f);
            ((vva) az3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        az3[] az3VarArr = this.a;
        az3 az3Var = az3VarArr[0];
        az3 az3Var2 = az3VarArr[1];
        az3VarArr[0] = az3Var2;
        az3VarArr[1] = az3Var;
        az3Var2.getClass();
        az3VarArr[0].setVisibility(0);
        az3VarArr[0].setScaleX(0.8f);
        az3VarArr[0].setScaleY(0.8f);
        az3VarArr[0].setAlpha(0.0f);
        az3VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = az3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        f73 f73Var = f73.h;
        ct8.u(translationY, f73Var, 320L);
        az3 az3Var3 = az3VarArr[1];
        az3Var3.getClass();
        az3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(f73Var).setDuration(320L).withEndAction(new zea(az3Var3, (byte) 5)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.c).b(this, rv7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.c).n(this, rv7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (az3 az3Var : this.a) {
            ((LinearLayout) az3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(aoa aoaVar) {
        this.I = aoaVar;
    }
}

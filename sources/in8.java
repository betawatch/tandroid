// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class in8 extends d01 {
    public static final /* synthetic */ int H1 = 0;
    public final int A1;
    public final int B1;
    public final boolean C1;
    public w52 D1;
    public final ArrayList E1;
    public final ArrayList F1;
    public final TLRPC.TL_userContact_old2 G1;
    public final yo4 k1;
    public final bn8 l1;
    public final LinearLayout m1;
    public final cn8 n1;
    public final View o1;
    public final View p1;
    public final TextView q1;
    public final e r1;
    public boolean s1;
    public final Paint t1;
    public int u1;
    public AnimatorSet v1;
    public AnimatorSet w1;
    public final int x1;
    public final int y1;
    public final int z1;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public in8(e eVar, xz2 xz2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final bqd bqdVar) {
        super(1, bqdVar, (Context) eVar.getParentActivity(), false);
        ArrayList g2;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        final int i2;
        this.t1 = new Paint(1);
        this.E1 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.F1 = arrayList4;
        String str4 = str2;
        String str5 = str3;
        String m = a03.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            g2 = an.g2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            g2 = an.g2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.C1 = true;
        } else {
            if (str != null) {
                zm zmVar = new zm();
                zmVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                zmVar.b = concat;
                zmVar.a.add(concat);
                arrayList4.add(zmVar);
                this.C1 = true;
            } else {
                String str6 = xz2Var.b;
                if (str6 != null) {
                    g2 = an.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    zm zmVar2 = new zm();
                    zmVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + xz2Var.m.phone;
                    zmVar2.b = str7;
                    zmVar2.a.add(str7);
                    arrayList4.add(zmVar2);
                }
            }
            g2 = null;
        }
        TLRPC.User user2 = (user != null || xz2Var == null) ? user : xz2Var.m;
        if (g2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                zm zmVar3 = (zm) arrayList5.get(i3);
                if (zmVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.F1.size();
                        ArrayList arrayList6 = this.F1;
                        if (i4 >= size) {
                            arrayList6.add(zmVar3);
                            break;
                        } else {
                            if (((zm) arrayList6.get(i4)).c(false).equals(zmVar3.c(false))) {
                                zmVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.E1.add(zmVar3);
                }
            }
            if (!g2.isEmpty()) {
                TLRPC.User user3 = (TLRPC.User) g2.get(0);
                arrayList = user3.restriction_reason;
                if (TextUtils.isEmpty(str4)) {
                    String str8 = user3.first_name;
                    str5 = user3.last_name;
                    str4 = str8;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                this.G1 = tL_userContact_old2;
                if (user2 == null) {
                    tL_userContact_old2.id = user2.id;
                    tL_userContact_old2.access_hash = user2.access_hash;
                    tL_userContact_old2.photo = user2.photo;
                    tL_userContact_old2.status = user2.status;
                    tL_userContact_old2.first_name = user2.first_name;
                    tL_userContact_old2.last_name = user2.last_name;
                    tL_userContact_old2.phone = user2.phone;
                    if (arrayList != null) {
                        tL_userContact_old2.restriction_reason = arrayList;
                    }
                } else {
                    tL_userContact_old2.first_name = str4;
                    tL_userContact_old2.last_name = str5;
                }
                this.r1 = eVar;
                final Activity parentActivity = eVar.getParentActivity();
                arrayList2 = this.E1;
                this.x1 = 1;
                arrayList3 = this.F1;
                if (arrayList3.size() <= 1 || !arrayList2.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        int i5 = this.x1;
                        this.y1 = i5;
                        int size2 = arrayList3.size() + i5;
                        this.x1 = size2;
                        this.z1 = size2;
                    } else {
                        this.y1 = -1;
                        this.z1 = -1;
                    }
                    if (arrayList2.isEmpty()) {
                        int i6 = this.x1;
                        this.A1 = i6;
                        int size3 = arrayList2.size() + i6;
                        this.x1 = size3;
                        this.B1 = size3;
                    } else {
                        this.A1 = -1;
                        this.B1 = -1;
                    }
                } else {
                    this.y1 = -1;
                    this.z1 = -1;
                    this.A1 = -1;
                    this.B1 = -1;
                }
                an8 an8Var = new an8(this, parentActivity, parentActivity);
                an8Var.setWillNotDraw(false);
                this.b = an8Var;
                this.w0 = false;
                this.x0 = false;
                this.k1 = new yo4((Object) this, (byte) 26);
                bn8 bn8Var = new bn8(this, parentActivity);
                this.l1 = bn8Var;
                bn8Var.setClipToPadding(false);
                bn8Var.setVerticalScrollBarEnabled(false);
                an8Var.addView(bn8Var, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.m1 = linearLayout;
                linearLayout.setOrientation(1);
                bn8Var.addView(linearLayout, hyg.x(-1, -1, 51));
                bn8Var.setOnScrollChangeListener(new ym8(this));
                i = this.x1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup E = this.k1.E(parentActivity, i2);
                    this.m1.addView(E, hyg.o(-1, -2));
                    if ((i2 >= this.y1 && i2 < this.z1) || (i2 >= this.A1 && i2 < this.B1)) {
                        E.setBackgroundDrawable(fqd.L0(false));
                        E.setOnClickListener(new vf((Object) this, i2, (Object) E, (byte) 12));
                        E.setOnLongClickListener(new View.OnLongClickListener() { // from class: zm8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                zm zmVar4;
                                in8 in8Var = in8.this;
                                int i7 = i2;
                                bqd bqdVar2 = bqdVar;
                                Activity activity = parentActivity;
                                int i8 = in8Var.y1;
                                if (i7 < i8 || i7 >= in8Var.z1) {
                                    int i9 = in8Var.A1;
                                    zmVar4 = (i7 < i9 || i7 >= in8Var.B1) ? null : (zm) in8Var.E1.get(i7 - i9);
                                } else {
                                    zmVar4 = (zm) in8Var.F1.get(i7 - i8);
                                }
                                if (zmVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zmVar4.c(false)));
                                if (w51.a(in8Var.r1)) {
                                    if (zmVar4.c == 3) {
                                        new w51((FrameLayout) in8Var.b, bqdVar2).k(false).j();
                                        return true;
                                    }
                                    h51 h51Var = new h51(activity, bqdVar2);
                                    int i10 = zmVar4.c;
                                    nj6 nj6Var = h51Var.b;
                                    if (i10 == 0) {
                                        nj6Var.setText(oo6.M0(2131746860, null));
                                        h51Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        nj6Var.setText(oo6.M0(2131751126, null));
                                        h51Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        nj6Var.setText(oo6.M0(2131743643, null));
                                        h51Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (an.H3()) {
                                        p51.f((FrameLayout) in8Var.b, h51Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                cn8 cn8Var = new cn8(this, parentActivity);
                this.n1 = cn8Var;
                hrd.h(fqd.b5, bqdVar, cn8Var);
                cn8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = fqd.d5;
                hrd.l(cn8Var, 1, i7, bqdVar);
                hrd.l(cn8Var, 3, fqd.C5, bqdVar);
                hrd.l(cn8Var, 5, i7, bqdVar);
                cn8Var.setOccupyStatusBar(false);
                cn8Var.setAlpha(0.0f);
                if (this.C1) {
                    cn8Var.setTitle(oo6.M0(2131745016, null));
                } else {
                    cn8Var.setTitle(oo6.M0(2131754442, null));
                }
                this.b.addView(cn8Var, hyg.c(-2.0f, -1));
                cn8Var.setActionBarMenuOnItemClick(new dn8(this));
                View view = new View(parentActivity);
                this.o1 = view;
                view.setAlpha(0.0f);
                int i8 = fqd.P5;
                hrd.h(i8, bqdVar, view);
                this.b.addView(view, hyg.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.p1 = view2;
                hrd.h(i8, bqdVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, hyg.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.q1 = textView;
                textView.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(fqd.u0(fqd.Bi, this.K0));
                textView.setTextSize(1, 14.0f);
                if (this.C1) {
                    textView.setText(oo6.M0(2131745016, null));
                } else {
                    textView.setText(oo6.M0(2131754442, null));
                }
                textView.setTypeface(an.o());
                int M = an.M(8.0f);
                int i9 = fqd.xi;
                int u0 = fqd.u0(i9, this.K0);
                int i10 = fqd.zi;
                int u02 = fqd.u0(i10, this.K0);
                f3a h0 = fqd.h0(M, M, M, M, u0, u02, u02);
                drd M2 = hrd.M(i9);
                drd M3 = hrd.M(i10);
                textView.setBackground(h0);
                hrd.j(textView, h0, M2, M3, bqdVar);
                an8Var.addView(textView, hyg.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new h46(this, bqdVar, (byte) 23));
            }
        }
        arrayList = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        this.G1 = tL_userContact_old22;
        if (user2 == null) {
        }
        this.r1 = eVar;
        final Activity parentActivity2 = eVar.getParentActivity();
        arrayList2 = this.E1;
        this.x1 = 1;
        arrayList3 = this.F1;
        if (arrayList3.size() <= 1) {
        }
        if (arrayList3.isEmpty()) {
        }
        if (arrayList2.isEmpty()) {
        }
        an8 an8Var2 = new an8(this, parentActivity2, parentActivity2);
        an8Var2.setWillNotDraw(false);
        this.b = an8Var2;
        this.w0 = false;
        this.x0 = false;
        this.k1 = new yo4((Object) this, (byte) 26);
        bn8 bn8Var2 = new bn8(this, parentActivity2);
        this.l1 = bn8Var2;
        bn8Var2.setClipToPadding(false);
        bn8Var2.setVerticalScrollBarEnabled(false);
        an8Var2.addView(bn8Var2, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.m1 = linearLayout2;
        linearLayout2.setOrientation(1);
        bn8Var2.addView(linearLayout2, hyg.x(-1, -1, 51));
        bn8Var2.setOnScrollChangeListener(new ym8(this));
        i = this.x1;
        while (i2 < i) {
        }
        cn8 cn8Var2 = new cn8(this, parentActivity2);
        this.n1 = cn8Var2;
        hrd.h(fqd.b5, bqdVar, cn8Var2);
        cn8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = fqd.d5;
        hrd.l(cn8Var2, 1, i72, bqdVar);
        hrd.l(cn8Var2, 3, fqd.C5, bqdVar);
        hrd.l(cn8Var2, 5, i72, bqdVar);
        cn8Var2.setOccupyStatusBar(false);
        cn8Var2.setAlpha(0.0f);
        if (this.C1) {
        }
        this.b.addView(cn8Var2, hyg.c(-2.0f, -1));
        cn8Var2.setActionBarMenuOnItemClick(new dn8(this));
        View view3 = new View(parentActivity2);
        this.o1 = view3;
        view3.setAlpha(0.0f);
        int i82 = fqd.P5;
        hrd.h(i82, bqdVar, view3);
        this.b.addView(view3, hyg.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.p1 = view22;
        hrd.h(i82, bqdVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, hyg.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.q1 = textView2;
        textView2.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(fqd.u0(fqd.Bi, this.K0));
        textView2.setTextSize(1, 14.0f);
        if (this.C1) {
        }
        textView2.setTypeface(an.o());
        int M4 = an.M(8.0f);
        int i92 = fqd.xi;
        int u03 = fqd.u0(i92, this.K0);
        int i102 = fqd.zi;
        int u022 = fqd.u0(i102, this.K0);
        f3a h02 = fqd.h0(M4, M4, M4, M4, u03, u022, u022);
        drd M22 = hrd.M(i92);
        drd M32 = hrd.M(i102);
        textView2.setBackground(h02);
        hrd.j(textView2, h02, M22, M32, bqdVar);
        an8Var2.addView(textView2, hyg.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new h46(this, bqdVar, (byte) 23));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(boolean z) {
        Integer num;
        AnimatorSet animatorSet;
        Integer num2 = 1;
        bn8 bn8Var = this.l1;
        View childAt = bn8Var.getChildAt(0);
        int top = childAt.getTop() - bn8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        cn8 cn8Var = this.n1;
        Object tag = cn8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                cn8Var.setTag(num);
                animatorSet = this.v1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.v1 = null;
                }
                View view = this.o1;
                if (z) {
                    cn8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.v1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.v1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(cn8Var, (Property<cn8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.v1.addListener(new fn8(this, (byte) 0));
                    this.v1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            cn8Var.setTag(num);
            animatorSet = this.v1;
            if (animatorSet != null) {
            }
            View view2 = this.o1;
            if (z) {
            }
        }
        if (this.u1 != top) {
            this.u1 = top;
            this.b.invalidate();
        }
        childAt.getBottom();
        bn8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - bn8Var.getScrollY() > bn8Var.getMeasuredHeight();
        View view3 = this.p1;
        if (z3) {
            if (view3.getTag() != null) {
                return;
            }
        } else if (view3.getTag() == null) {
            return;
        } else {
            num2 = null;
        }
        view3.setTag(num2);
        AnimatorSet animatorSet4 = this.w1;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
            this.w1 = null;
        }
        if (!z) {
            view3.setAlpha(z3 ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.w1 = animatorSet5;
        animatorSet5.setDuration(180L);
        this.w1.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.ALPHA, z3 ? 1.0f : 0.0f));
        this.w1.addListener(new fn8(this, (byte) 1));
        this.w1.start();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            z0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onStart() {
        super.onStart();
        p51.a((FrameLayout) this.b, new d10((byte) 10));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        p51.h((FrameLayout) this.b);
    }

    @Override // d01
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TextView textView = this.q1;
        if (textView != null) {
            int u0 = fqd.u0(fqd.Bi, this.K0);
            if (!textView.isEnabled()) {
                u0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ea8 extends ny0 {
    public static final /* synthetic */ int H1 = 0;
    public final int A1;
    public final int B1;
    public final boolean C1;
    public j22 D1;
    public final ArrayList E1;
    public final ArrayList F1;
    public final TLRPC.TL_userContact_old2 G1;
    public final i88 k1;
    public final ba8 l1;
    public final LinearLayout m1;
    public final s30 n1;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ea8(e eVar, tu2 tu2Var, w8d w8dVar, Uri uri, File file, String str, String str2, String str3, final ave aveVar) {
        super(1, aveVar, (Context) eVar.getParentActivity(), false);
        ArrayList g2;
        ArrayList<nrc> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        final int i2;
        byte b = 1;
        this.t1 = new Paint(1);
        this.E1 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.F1 = arrayList4;
        String str4 = str2;
        String str5 = str3;
        String m = wu2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            g2 = pm.g2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            g2 = pm.g2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.C1 = true;
        } else {
            if (str != null) {
                om omVar = new om();
                omVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                omVar.b = concat;
                omVar.a.add(concat);
                arrayList4.add(omVar);
                this.C1 = true;
            } else {
                String str6 = tu2Var.b;
                if (str6 != null) {
                    g2 = pm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    om omVar2 = new om();
                    omVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + tu2Var.m.phone;
                    omVar2.b = str7;
                    omVar2.a.add(str7);
                    arrayList4.add(omVar2);
                }
            }
            g2 = null;
        }
        w8d w8dVar2 = (w8dVar != null || tu2Var == null) ? w8dVar : tu2Var.m;
        if (g2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                om omVar3 = (om) arrayList5.get(i3);
                if (omVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.F1.size();
                        ArrayList arrayList6 = this.F1;
                        if (i4 >= size) {
                            arrayList6.add(omVar3);
                            break;
                        } else {
                            if (((om) arrayList6.get(i4)).c(false).equals(omVar3.c(false))) {
                                omVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.E1.add(omVar3);
                }
            }
            if (!g2.isEmpty()) {
                w8d w8dVar3 = (w8d) g2.get(0);
                arrayList = w8dVar3.restriction_reason;
                if (TextUtils.isEmpty(str4)) {
                    String str8 = w8dVar3.first_name;
                    str5 = w8dVar3.last_name;
                    str4 = str8;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                this.G1 = tL_userContact_old2;
                if (w8dVar2 == null) {
                    tL_userContact_old2.id = w8dVar2.id;
                    tL_userContact_old2.access_hash = w8dVar2.access_hash;
                    tL_userContact_old2.photo = w8dVar2.photo;
                    tL_userContact_old2.status = w8dVar2.status;
                    tL_userContact_old2.first_name = w8dVar2.first_name;
                    tL_userContact_old2.last_name = w8dVar2.last_name;
                    tL_userContact_old2.phone = w8dVar2.phone;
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
                da2 da2Var = new da2(this, parentActivity, parentActivity);
                da2Var.setWillNotDraw(false);
                this.b = da2Var;
                this.w0 = false;
                this.x0 = false;
                this.k1 = new i88(this, b);
                ba8 ba8Var = new ba8(this, parentActivity);
                this.l1 = ba8Var;
                ba8Var.setClipToPadding(false);
                ba8Var.setVerticalScrollBarEnabled(false);
                da2Var.addView(ba8Var, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.m1 = linearLayout;
                linearLayout.setOrientation(1);
                ba8Var.addView(linearLayout, f2i.x(-1, -1, 51));
                ba8Var.setOnScrollChangeListener(new z98(this));
                i = this.x1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup P = this.k1.P(parentActivity, i2);
                    this.m1.addView(P, f2i.o(-1, -2));
                    if ((i2 >= this.y1 && i2 < this.z1) || (i2 >= this.A1 && i2 < this.B1)) {
                        P.setBackgroundDrawable(eve.L0(false));
                        P.setOnClickListener(new ag((Object) this, i2, (Object) P, (byte) 12));
                        P.setOnLongClickListener(new View.OnLongClickListener() { // from class: aa8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                om omVar4;
                                ea8 ea8Var = ea8.this;
                                int i7 = i2;
                                ave aveVar2 = aveVar;
                                Activity activity = parentActivity;
                                int i8 = ea8Var.y1;
                                if (i7 < i8 || i7 >= ea8Var.z1) {
                                    int i9 = ea8Var.A1;
                                    omVar4 = (i7 < i9 || i7 >= ea8Var.B1) ? null : (om) ea8Var.E1.get(i7 - i9);
                                } else {
                                    omVar4 = (om) ea8Var.F1.get(i7 - i8);
                                }
                                if (omVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", omVar4.c(false)));
                                if (d41.a(ea8Var.r1)) {
                                    if (omVar4.c == 3) {
                                        new d41((FrameLayout) ea8Var.b, aveVar2).k(false).j();
                                        return true;
                                    }
                                    o31 o31Var = new o31(activity, aveVar2);
                                    int i10 = omVar4.c;
                                    x76 x76Var = o31Var.b;
                                    if (i10 == 0) {
                                        x76Var.setText(md6.M0(2131746827, null));
                                        o31Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        x76Var.setText(md6.M0(2131751126, null));
                                        o31Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        x76Var.setText(md6.M0(2131743545, null));
                                        o31Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (pm.H3()) {
                                        w31.f((FrameLayout) ea8Var.b, o31Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                s30 s30Var = new s30((byte) 2, parentActivity, this);
                this.n1 = s30Var;
                fwe.h(eve.b5, aveVar, s30Var);
                s30Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = eve.d5;
                fwe.l(s30Var, 1, i7, aveVar);
                fwe.l(s30Var, 3, eve.C5, aveVar);
                fwe.l(s30Var, 5, i7, aveVar);
                s30Var.setOccupyStatusBar(false);
                s30Var.setAlpha(0.0f);
                if (this.C1) {
                    s30Var.setTitle(md6.M0(2131744983, null));
                } else {
                    s30Var.setTitle(md6.M0(2131754442, null));
                }
                this.b.addView(s30Var, f2i.c(-2.0f, -1));
                s30Var.setActionBarMenuOnItemClick(new kn5(this, (byte) 23));
                View view = new View(parentActivity);
                this.o1 = view;
                view.setAlpha(0.0f);
                int i8 = eve.P5;
                fwe.h(i8, aveVar, view);
                this.b.addView(view, f2i.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.p1 = view2;
                fwe.h(i8, aveVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, f2i.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.q1 = textView;
                textView.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(eve.u0(eve.Bi, this.K0));
                textView.setTextSize(1, 14.0f);
                if (this.C1) {
                    textView.setText(md6.M0(2131744983, null));
                } else {
                    textView.setText(md6.M0(2131754442, null));
                }
                textView.setTypeface(pm.o());
                int M = pm.M(8.0f);
                int i9 = eve.xi;
                int u0 = eve.u0(i9, this.K0);
                int i10 = eve.zi;
                int u02 = eve.u0(i10, this.K0);
                km9 h0 = eve.h0(M, M, M, M, u0, u02, u02);
                bwe M2 = fwe.M(i9);
                bwe M3 = fwe.M(i10);
                textView.setBackground(h0);
                fwe.j(textView, h0, M2, M3, aveVar);
                da2Var.addView(textView, f2i.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new iv5(this, aveVar, (byte) 22));
            }
        }
        arrayList = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        this.G1 = tL_userContact_old22;
        if (w8dVar2 == null) {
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
        da2 da2Var2 = new da2(this, parentActivity2, parentActivity2);
        da2Var2.setWillNotDraw(false);
        this.b = da2Var2;
        this.w0 = false;
        this.x0 = false;
        this.k1 = new i88(this, b);
        ba8 ba8Var2 = new ba8(this, parentActivity2);
        this.l1 = ba8Var2;
        ba8Var2.setClipToPadding(false);
        ba8Var2.setVerticalScrollBarEnabled(false);
        da2Var2.addView(ba8Var2, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.m1 = linearLayout2;
        linearLayout2.setOrientation(1);
        ba8Var2.addView(linearLayout2, f2i.x(-1, -1, 51));
        ba8Var2.setOnScrollChangeListener(new z98(this));
        i = this.x1;
        while (i2 < i) {
        }
        s30 s30Var2 = new s30((byte) 2, parentActivity2, this);
        this.n1 = s30Var2;
        fwe.h(eve.b5, aveVar, s30Var2);
        s30Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = eve.d5;
        fwe.l(s30Var2, 1, i72, aveVar);
        fwe.l(s30Var2, 3, eve.C5, aveVar);
        fwe.l(s30Var2, 5, i72, aveVar);
        s30Var2.setOccupyStatusBar(false);
        s30Var2.setAlpha(0.0f);
        if (this.C1) {
        }
        this.b.addView(s30Var2, f2i.c(-2.0f, -1));
        s30Var2.setActionBarMenuOnItemClick(new kn5(this, (byte) 23));
        View view3 = new View(parentActivity2);
        this.o1 = view3;
        view3.setAlpha(0.0f);
        int i82 = eve.P5;
        fwe.h(i82, aveVar, view3);
        this.b.addView(view3, f2i.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.p1 = view22;
        fwe.h(i82, aveVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, f2i.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.q1 = textView2;
        textView2.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(eve.u0(eve.Bi, this.K0));
        textView2.setTextSize(1, 14.0f);
        if (this.C1) {
        }
        textView2.setTypeface(pm.o());
        int M4 = pm.M(8.0f);
        int i92 = eve.xi;
        int u03 = eve.u0(i92, this.K0);
        int i102 = eve.zi;
        int u022 = eve.u0(i102, this.K0);
        km9 h02 = eve.h0(M4, M4, M4, M4, u03, u022, u022);
        bwe M22 = fwe.M(i92);
        bwe M32 = fwe.M(i102);
        textView2.setBackground(h02);
        fwe.j(textView2, h02, M22, M32, aveVar);
        da2Var2.addView(textView2, f2i.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new iv5(this, aveVar, (byte) 22));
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
        ba8 ba8Var = this.l1;
        View childAt = ba8Var.getChildAt(0);
        int top = childAt.getTop() - ba8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        s30 s30Var = this.n1;
        Object tag = s30Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                s30Var.setTag(num);
                animatorSet = this.v1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.v1 = null;
                }
                View view = this.o1;
                if (z) {
                    s30Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.v1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.v1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(s30Var, (Property<s30, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.v1.addListener(new ca8(this, (byte) 0));
                    this.v1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            s30Var.setTag(num);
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
        ba8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - ba8Var.getScrollY() > ba8Var.getMeasuredHeight();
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
        this.w1.addListener(new ca8(this, (byte) 1));
        this.w1.start();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            z0();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        w31.a((FrameLayout) this.b, new j00((byte) 10));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        w31.h((FrameLayout) this.b);
    }

    @Override // ny0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TextView textView = this.q1;
        if (textView != null) {
            int u0 = eve.u0(eve.Bi, this.K0);
            if (!textView.isEnabled()) {
                u0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }
}

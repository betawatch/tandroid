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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rh8 extends dz0 {
    public static final /* synthetic */ int H1 = 0;
    public final int A1;
    public final int B1;
    public final boolean C1;
    public a42 D1;
    public final ArrayList E1;
    public final ArrayList F1;
    public final TLRPC.TL_userContact_old2 G1;
    public final nk4 k1;
    public final oh8 l1;
    public final LinearLayout m1;
    public final y30 n1;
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
    public rh8(e eVar, gx2 gx2Var, k2d k2dVar, Uri uri, File file, String str, String str2, String str3, final ule uleVar) {
        super(1, uleVar, (Context) eVar.getParentActivity(), false);
        ArrayList g2;
        ArrayList<ooc> arrayList;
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
        String m = jx2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            g2 = nm.g2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            g2 = nm.g2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.C1 = true;
        } else {
            if (str != null) {
                mm mmVar = new mm();
                mmVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                mmVar.b = concat;
                mmVar.a.add(concat);
                arrayList4.add(mmVar);
                this.C1 = true;
            } else {
                String str6 = gx2Var.b;
                if (str6 != null) {
                    g2 = nm.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    mm mmVar2 = new mm();
                    mmVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + gx2Var.m.phone;
                    mmVar2.b = str7;
                    mmVar2.a.add(str7);
                    arrayList4.add(mmVar2);
                }
            }
            g2 = null;
        }
        k2d k2dVar2 = (k2dVar != null || gx2Var == null) ? k2dVar : gx2Var.m;
        if (g2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                mm mmVar3 = (mm) arrayList5.get(i3);
                if (mmVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.F1.size();
                        ArrayList arrayList6 = this.F1;
                        if (i4 >= size) {
                            arrayList6.add(mmVar3);
                            break;
                        } else {
                            if (((mm) arrayList6.get(i4)).c(false).equals(mmVar3.c(false))) {
                                mmVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.E1.add(mmVar3);
                }
            }
            if (!g2.isEmpty()) {
                k2d k2dVar3 = (k2d) g2.get(0);
                arrayList = k2dVar3.restriction_reason;
                if (TextUtils.isEmpty(str4)) {
                    String str8 = k2dVar3.first_name;
                    str5 = k2dVar3.last_name;
                    str4 = str8;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                this.G1 = tL_userContact_old2;
                if (k2dVar2 == null) {
                    tL_userContact_old2.id = k2dVar2.id;
                    tL_userContact_old2.access_hash = k2dVar2.access_hash;
                    tL_userContact_old2.photo = k2dVar2.photo;
                    tL_userContact_old2.status = k2dVar2.status;
                    tL_userContact_old2.first_name = k2dVar2.first_name;
                    tL_userContact_old2.last_name = k2dVar2.last_name;
                    tL_userContact_old2.phone = k2dVar2.phone;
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
                gc2 gc2Var = new gc2(this, parentActivity, parentActivity);
                gc2Var.setWillNotDraw(false);
                this.b = gc2Var;
                this.w0 = false;
                this.x0 = false;
                this.k1 = new nk4(this);
                oh8 oh8Var = new oh8(this, parentActivity);
                this.l1 = oh8Var;
                oh8Var.setClipToPadding(false);
                oh8Var.setVerticalScrollBarEnabled(false);
                gc2Var.addView(oh8Var, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.m1 = linearLayout;
                linearLayout.setOrientation(1);
                oh8Var.addView(linearLayout, euh.x(-1, -1, 51));
                oh8Var.setOnScrollChangeListener(new mh8(this));
                i = this.x1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup F1 = this.k1.F1(parentActivity, i2);
                    this.m1.addView(F1, euh.o(-1, -2));
                    if ((i2 >= this.y1 && i2 < this.z1) || (i2 >= this.A1 && i2 < this.B1)) {
                        F1.setBackgroundDrawable(yle.L0(false));
                        F1.setOnClickListener(new yf((Object) this, i2, (Object) F1, (byte) 12));
                        F1.setOnLongClickListener(new View.OnLongClickListener() { // from class: nh8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                mm mmVar4;
                                rh8 rh8Var = rh8.this;
                                int i7 = i2;
                                ule uleVar2 = uleVar;
                                Activity activity = parentActivity;
                                int i8 = rh8Var.y1;
                                if (i7 < i8 || i7 >= rh8Var.z1) {
                                    int i9 = rh8Var.A1;
                                    mmVar4 = (i7 < i9 || i7 >= rh8Var.B1) ? null : (mm) rh8Var.E1.get(i7 - i9);
                                } else {
                                    mmVar4 = (mm) rh8Var.F1.get(i7 - i8);
                                }
                                if (mmVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", mmVar4.c(false)));
                                if (v41.a(rh8Var.r1)) {
                                    if (mmVar4.c == 3) {
                                        new v41((FrameLayout) rh8Var.b, uleVar2).k(false).j();
                                        return true;
                                    }
                                    g41 g41Var = new g41(activity, uleVar2);
                                    int i10 = mmVar4.c;
                                    od6 od6Var = g41Var.b;
                                    if (i10 == 0) {
                                        od6Var.setText(fj6.M0(2131746827, null));
                                        g41Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        od6Var.setText(fj6.M0(2131751126, null));
                                        g41Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        od6Var.setText(fj6.M0(2131743609, null));
                                        g41Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (nm.H3()) {
                                        o41.f((FrameLayout) rh8Var.b, g41Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                y30 y30Var = new y30((byte) 2, parentActivity, this);
                this.n1 = y30Var;
                ane.h(yle.b5, uleVar, y30Var);
                y30Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = yle.d5;
                ane.l(y30Var, 1, i7, uleVar);
                ane.l(y30Var, 3, yle.C5, uleVar);
                ane.l(y30Var, 5, i7, uleVar);
                y30Var.setOccupyStatusBar(false);
                y30Var.setAlpha(0.0f);
                if (this.C1) {
                    y30Var.setTitle(fj6.M0(2131744983, null));
                } else {
                    y30Var.setTitle(fj6.M0(2131754442, null));
                }
                this.b.addView(y30Var, euh.c(-2.0f, -1));
                y30Var.setActionBarMenuOnItemClick(new gz5(this, (byte) 20));
                View view = new View(parentActivity);
                this.o1 = view;
                view.setAlpha(0.0f);
                int i8 = yle.P5;
                ane.h(i8, uleVar, view);
                this.b.addView(view, euh.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.p1 = view2;
                ane.h(i8, uleVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, euh.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.q1 = textView;
                textView.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(yle.u0(yle.Bi, this.K0));
                textView.setTextSize(1, 14.0f);
                if (this.C1) {
                    textView.setText(fj6.M0(2131744983, null));
                } else {
                    textView.setText(fj6.M0(2131754442, null));
                }
                textView.setTypeface(nm.o());
                int M = nm.M(8.0f);
                int i9 = yle.xi;
                int u0 = yle.u0(i9, this.K0);
                int i10 = yle.zi;
                int u02 = yle.u0(i10, this.K0);
                qw9 h0 = yle.h0(M, M, M, M, u0, u02, u02);
                wme M2 = ane.M(i9);
                wme M3 = ane.M(i10);
                textView.setBackground(h0);
                ane.j(textView, h0, M2, M3, uleVar);
                gc2Var.addView(textView, euh.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new wy5(this, uleVar, (byte) 23));
            }
        }
        arrayList = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        this.G1 = tL_userContact_old22;
        if (k2dVar2 == null) {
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
        gc2 gc2Var2 = new gc2(this, parentActivity2, parentActivity2);
        gc2Var2.setWillNotDraw(false);
        this.b = gc2Var2;
        this.w0 = false;
        this.x0 = false;
        this.k1 = new nk4(this);
        oh8 oh8Var2 = new oh8(this, parentActivity2);
        this.l1 = oh8Var2;
        oh8Var2.setClipToPadding(false);
        oh8Var2.setVerticalScrollBarEnabled(false);
        gc2Var2.addView(oh8Var2, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.m1 = linearLayout2;
        linearLayout2.setOrientation(1);
        oh8Var2.addView(linearLayout2, euh.x(-1, -1, 51));
        oh8Var2.setOnScrollChangeListener(new mh8(this));
        i = this.x1;
        while (i2 < i) {
        }
        y30 y30Var2 = new y30((byte) 2, parentActivity2, this);
        this.n1 = y30Var2;
        ane.h(yle.b5, uleVar, y30Var2);
        y30Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = yle.d5;
        ane.l(y30Var2, 1, i72, uleVar);
        ane.l(y30Var2, 3, yle.C5, uleVar);
        ane.l(y30Var2, 5, i72, uleVar);
        y30Var2.setOccupyStatusBar(false);
        y30Var2.setAlpha(0.0f);
        if (this.C1) {
        }
        this.b.addView(y30Var2, euh.c(-2.0f, -1));
        y30Var2.setActionBarMenuOnItemClick(new gz5(this, (byte) 20));
        View view3 = new View(parentActivity2);
        this.o1 = view3;
        view3.setAlpha(0.0f);
        int i82 = yle.P5;
        ane.h(i82, uleVar, view3);
        this.b.addView(view3, euh.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.p1 = view22;
        ane.h(i82, uleVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, euh.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.q1 = textView2;
        textView2.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(yle.u0(yle.Bi, this.K0));
        textView2.setTextSize(1, 14.0f);
        if (this.C1) {
        }
        textView2.setTypeface(nm.o());
        int M4 = nm.M(8.0f);
        int i92 = yle.xi;
        int u03 = yle.u0(i92, this.K0);
        int i102 = yle.zi;
        int u022 = yle.u0(i102, this.K0);
        qw9 h02 = yle.h0(M4, M4, M4, M4, u03, u022, u022);
        wme M22 = ane.M(i92);
        wme M32 = ane.M(i102);
        textView2.setBackground(h02);
        ane.j(textView2, h02, M22, M32, uleVar);
        gc2Var2.addView(textView2, euh.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new wy5(this, uleVar, (byte) 23));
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
        oh8 oh8Var = this.l1;
        View childAt = oh8Var.getChildAt(0);
        int top = childAt.getTop() - oh8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        y30 y30Var = this.n1;
        Object tag = y30Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                y30Var.setTag(num);
                animatorSet = this.v1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.v1 = null;
                }
                View view = this.o1;
                if (z) {
                    y30Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.v1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.v1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(y30Var, (Property<y30, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.v1.addListener(new ph8(this, (byte) 0));
                    this.v1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            y30Var.setTag(num);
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
        oh8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - oh8Var.getScrollY() > oh8Var.getMeasuredHeight();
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
        this.w1.addListener(new ph8(this, (byte) 1));
        this.w1.start();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            z0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        o41.a((FrameLayout) this.b, new o00((byte) 10));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        o41.h((FrameLayout) this.b);
    }

    @Override // dz0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TextView textView = this.q1;
        if (textView != null) {
            int u0 = yle.u0(yle.Bi, this.K0);
            if (!textView.isEnabled()) {
                u0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }
}

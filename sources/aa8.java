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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class aa8 extends my0 {
    public static final /* synthetic */ int I1 = 0;
    public final int A1;
    public final int B1;
    public final int C1;
    public final boolean D1;
    public t32 E1;
    public final ArrayList F1;
    public final ArrayList G1;
    public final TLRPC.TL_userContact_old2 H1;
    public final tk3 l1;
    public final t98 m1;
    public final LinearLayout n1;
    public final u98 o1;
    public final View p1;
    public final View q1;
    public final TextView r1;
    public final e s1;
    public boolean t1;
    public final Paint u1;
    public int v1;
    public AnimatorSet w1;
    public AnimatorSet x1;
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
    public aa8(e eVar, ow2 ow2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final wqb wqbVar) {
        super(1, wqbVar, (Context) eVar.getParentActivity(), false);
        ArrayList c2;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        final int i2;
        this.u1 = new Paint(1);
        this.F1 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.G1 = arrayList4;
        String str4 = str2;
        String str5 = str3;
        String m = rw2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            c2 = hm.c2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            c2 = hm.c2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.D1 = true;
        } else {
            if (str != null) {
                gm gmVar = new gm();
                gmVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                gmVar.b = concat;
                gmVar.a.add(concat);
                arrayList4.add(gmVar);
                this.D1 = true;
            } else {
                String str6 = ow2Var.b;
                if (str6 != null) {
                    c2 = hm.c2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    gm gmVar2 = new gm();
                    gmVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + ow2Var.m.phone;
                    gmVar2.b = str7;
                    gmVar2.a.add(str7);
                    arrayList4.add(gmVar2);
                }
            }
            c2 = null;
        }
        TLRPC.User user2 = (user != null || ow2Var == null) ? user : ow2Var.m;
        if (c2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                gm gmVar3 = (gm) arrayList5.get(i3);
                if (gmVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.G1.size();
                        ArrayList arrayList6 = this.G1;
                        if (i4 >= size) {
                            arrayList6.add(gmVar3);
                            break;
                        } else {
                            if (((gm) arrayList6.get(i4)).c(false).equals(gmVar3.c(false))) {
                                gmVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.F1.add(gmVar3);
                }
            }
            if (!c2.isEmpty()) {
                TLRPC.User user3 = (TLRPC.User) c2.get(0);
                arrayList = user3.restriction_reason;
                if (TextUtils.isEmpty(str4)) {
                    String str8 = user3.first_name;
                    str5 = user3.last_name;
                    str4 = str8;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                this.H1 = tL_userContact_old2;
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
                this.s1 = eVar;
                final Activity parentActivity = eVar.getParentActivity();
                arrayList2 = this.F1;
                this.y1 = 1;
                arrayList3 = this.G1;
                if (arrayList3.size() <= 1 || !arrayList2.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        int i5 = this.y1;
                        this.z1 = i5;
                        int size2 = arrayList3.size() + i5;
                        this.y1 = size2;
                        this.A1 = size2;
                    } else {
                        this.z1 = -1;
                        this.A1 = -1;
                    }
                    if (arrayList2.isEmpty()) {
                        int i6 = this.y1;
                        this.B1 = i6;
                        int size3 = arrayList2.size() + i6;
                        this.y1 = size3;
                        this.C1 = size3;
                    } else {
                        this.B1 = -1;
                        this.C1 = -1;
                    }
                } else {
                    this.z1 = -1;
                    this.A1 = -1;
                    this.B1 = -1;
                    this.C1 = -1;
                }
                s98 s98Var = new s98(this, parentActivity, parentActivity);
                s98Var.setWillNotDraw(false);
                this.b = s98Var;
                this.v0 = false;
                this.w0 = false;
                this.l1 = new tk3((Object) this, (byte) 27);
                t98 t98Var = new t98(this, parentActivity);
                this.m1 = t98Var;
                t98Var.setClipToPadding(false);
                t98Var.setVerticalScrollBarEnabled(false);
                s98Var.addView(t98Var, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.n1 = linearLayout;
                linearLayout.setOrientation(1);
                t98Var.addView(linearLayout, dve.x(-1, -1, 51));
                t98Var.setOnScrollChangeListener(new q98(this));
                i = this.y1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup y = this.l1.y(parentActivity, i2);
                    this.n1.addView(y, dve.o(-1, -2));
                    if ((i2 >= this.z1 && i2 < this.A1) || (i2 >= this.B1 && i2 < this.C1)) {
                        y.setBackgroundDrawable(brb.L0(false));
                        y.setOnClickListener(new af((Object) this, i2, (Object) y, (byte) 12));
                        y.setOnLongClickListener(new View.OnLongClickListener() { // from class: r98
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                gm gmVar4;
                                aa8 aa8Var = aa8.this;
                                int i7 = i2;
                                wqb wqbVar2 = wqbVar;
                                Activity activity = parentActivity;
                                int i8 = aa8Var.z1;
                                if (i7 < i8 || i7 >= aa8Var.A1) {
                                    int i9 = aa8Var.B1;
                                    gmVar4 = (i7 < i9 || i7 >= aa8Var.C1) ? null : (gm) aa8Var.F1.get(i7 - i9);
                                } else {
                                    gmVar4 = (gm) aa8Var.G1.get(i7 - i8);
                                }
                                if (gmVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gmVar4.c(false)));
                                if (d41.a(aa8Var.s1)) {
                                    if (gmVar4.c == 3) {
                                        new d41((FrameLayout) aa8Var.b, wqbVar2).k(false).j();
                                        return true;
                                    }
                                    n31 n31Var = new n31(activity, wqbVar2);
                                    int i10 = gmVar4.c;
                                    n86 n86Var = n31Var.b;
                                    if (i10 == 0) {
                                        n86Var.setText(nd6.M0(2131746990, null));
                                        n31Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        n86Var.setText(nd6.M0(2131751136, null));
                                        n31Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        n86Var.setText(nd6.M0(2131743815, null));
                                        n31Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (hm.C3()) {
                                        v31.f((FrameLayout) aa8Var.b, n31Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                u98 u98Var = new u98(this, parentActivity);
                this.o1 = u98Var;
                asb.h(brb.h5, wqbVar, u98Var);
                u98Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = brb.j5;
                asb.l(u98Var, 1, i7, wqbVar);
                asb.l(u98Var, 3, brb.I5, wqbVar);
                asb.l(u98Var, 5, i7, wqbVar);
                u98Var.setOccupyStatusBar(false);
                u98Var.setAlpha(0.0f);
                if (this.D1) {
                    u98Var.setTitle(nd6.M0(2131745156, null));
                } else {
                    u98Var.setTitle(nd6.M0(2131754442, null));
                }
                this.b.addView(u98Var, dve.c(-2.0f, -1));
                u98Var.setActionBarMenuOnItemClick(new v98(this));
                View view = new View(parentActivity);
                this.p1 = view;
                view.setAlpha(0.0f);
                int i8 = brb.V5;
                asb.h(i8, wqbVar, view);
                this.b.addView(view, dve.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.q1 = view2;
                asb.h(i8, wqbVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, dve.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.r1 = textView;
                textView.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(brb.v0(brb.Ji, this.J0));
                textView.setTextSize(1, 14.0f);
                if (this.D1) {
                    textView.setText(nd6.M0(2131745156, null));
                } else {
                    textView.setText(nd6.M0(2131754442, null));
                }
                textView.setTypeface(hm.o());
                int L = hm.L(8.0f);
                int i9 = brb.Fi;
                int v0 = brb.v0(i9, this.J0);
                int i10 = brb.Hi;
                int v02 = brb.v0(i10, this.J0);
                hg0 i0 = brb.i0(L, L, L, L, v0, v02, v02);
                wrb M = asb.M(i9);
                wrb M2 = asb.M(i10);
                textView.setBackground(i0);
                asb.j(textView, i0, M, M2, wqbVar);
                s98Var.addView(textView, dve.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new qx5(this, wqbVar, (byte) 19));
            }
        }
        arrayList = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        this.H1 = tL_userContact_old22;
        if (user2 == null) {
        }
        this.s1 = eVar;
        final Activity parentActivity2 = eVar.getParentActivity();
        arrayList2 = this.F1;
        this.y1 = 1;
        arrayList3 = this.G1;
        if (arrayList3.size() <= 1) {
        }
        if (arrayList3.isEmpty()) {
        }
        if (arrayList2.isEmpty()) {
        }
        s98 s98Var2 = new s98(this, parentActivity2, parentActivity2);
        s98Var2.setWillNotDraw(false);
        this.b = s98Var2;
        this.v0 = false;
        this.w0 = false;
        this.l1 = new tk3((Object) this, (byte) 27);
        t98 t98Var2 = new t98(this, parentActivity2);
        this.m1 = t98Var2;
        t98Var2.setClipToPadding(false);
        t98Var2.setVerticalScrollBarEnabled(false);
        s98Var2.addView(t98Var2, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.n1 = linearLayout2;
        linearLayout2.setOrientation(1);
        t98Var2.addView(linearLayout2, dve.x(-1, -1, 51));
        t98Var2.setOnScrollChangeListener(new q98(this));
        i = this.y1;
        while (i2 < i) {
        }
        u98 u98Var2 = new u98(this, parentActivity2);
        this.o1 = u98Var2;
        asb.h(brb.h5, wqbVar, u98Var2);
        u98Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = brb.j5;
        asb.l(u98Var2, 1, i72, wqbVar);
        asb.l(u98Var2, 3, brb.I5, wqbVar);
        asb.l(u98Var2, 5, i72, wqbVar);
        u98Var2.setOccupyStatusBar(false);
        u98Var2.setAlpha(0.0f);
        if (this.D1) {
        }
        this.b.addView(u98Var2, dve.c(-2.0f, -1));
        u98Var2.setActionBarMenuOnItemClick(new v98(this));
        View view3 = new View(parentActivity2);
        this.p1 = view3;
        view3.setAlpha(0.0f);
        int i82 = brb.V5;
        asb.h(i82, wqbVar, view3);
        this.b.addView(view3, dve.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.q1 = view22;
        asb.h(i82, wqbVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, dve.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.r1 = textView2;
        textView2.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(brb.v0(brb.Ji, this.J0));
        textView2.setTextSize(1, 14.0f);
        if (this.D1) {
        }
        textView2.setTypeface(hm.o());
        int L2 = hm.L(8.0f);
        int i92 = brb.Fi;
        int v03 = brb.v0(i92, this.J0);
        int i102 = brb.Hi;
        int v022 = brb.v0(i102, this.J0);
        hg0 i02 = brb.i0(L2, L2, L2, L2, v03, v022, v022);
        wrb M3 = asb.M(i92);
        wrb M22 = asb.M(i102);
        textView2.setBackground(i02);
        asb.j(textView2, i02, M3, M22, wqbVar);
        s98Var2.addView(textView2, dve.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new qx5(this, wqbVar, (byte) 19));
    }

    @Override // my0
    public final boolean D() {
        return false;
    }

    public final void E0() {
        TextView textView = this.r1;
        if (textView != null) {
            int v0 = brb.v0(brb.Ji, this.J0);
            if (!textView.isEnabled()) {
                v0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != v0) {
                textView.setTextColor(v0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0(boolean z) {
        Integer num;
        AnimatorSet animatorSet;
        Integer num2 = 1;
        t98 t98Var = this.m1;
        View childAt = t98Var.getChildAt(0);
        int top = childAt.getTop() - t98Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        u98 u98Var = this.o1;
        Object tag = u98Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                u98Var.setTag(num);
                animatorSet = this.w1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.w1 = null;
                }
                View view = this.p1;
                if (z) {
                    u98Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.w1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.w1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(u98Var, (Property<u98, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.w1.addListener(new x98(this, (byte) 0));
                    this.w1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            u98Var.setTag(num);
            animatorSet = this.w1;
            if (animatorSet != null) {
            }
            View view2 = this.p1;
            if (z) {
            }
        }
        if (this.v1 != top) {
            this.v1 = top;
            this.b.invalidate();
        }
        childAt.getBottom();
        t98Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - t98Var.getScrollY() > t98Var.getMeasuredHeight();
        View view3 = this.q1;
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
        AnimatorSet animatorSet4 = this.x1;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
            this.x1 = null;
        }
        if (!z) {
            view3.setAlpha(z3 ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.x1 = animatorSet5;
        animatorSet5.setDuration(180L);
        this.x1.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.ALPHA, z3 ? 1.0f : 0.0f));
        this.x1.addListener(new x98(this, (byte) 1));
        this.x1.start();
    }

    @Override // my0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        v31.a((FrameLayout) this.b, new oz((byte) 10));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        v31.h((FrameLayout) this.b);
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            E0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}

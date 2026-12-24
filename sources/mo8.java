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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mo8 extends i01 {
    public static final /* synthetic */ int H1 = 0;
    public final int A1;
    public final int B1;
    public final boolean C1;
    public e62 D1;
    public final ArrayList E1;
    public final ArrayList F1;
    public final TLRPC.TL_userContact_old2 G1;
    public final up4 k1;
    public final fo8 l1;
    public final LinearLayout m1;
    public final go8 n1;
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
    public mo8(e eVar, g03 g03Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final h8c h8cVar) {
        super(1, h8cVar, (Context) eVar.getParentActivity(), false);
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
        String m = j03.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            g2 = cn.g2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            g2 = cn.g2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.C1 = true;
        } else {
            if (str != null) {
                bn bnVar = new bn();
                bnVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                bnVar.b = concat;
                bnVar.a.add(concat);
                arrayList4.add(bnVar);
                this.C1 = true;
            } else {
                String str6 = g03Var.b;
                if (str6 != null) {
                    g2 = cn.g2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    bn bnVar2 = new bn();
                    bnVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + g03Var.m.phone;
                    bnVar2.b = str7;
                    bnVar2.a.add(str7);
                    arrayList4.add(bnVar2);
                }
            }
            g2 = null;
        }
        TLRPC.User user2 = (user != null || g03Var == null) ? user : g03Var.m;
        if (g2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                bn bnVar3 = (bn) arrayList5.get(i3);
                if (bnVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.F1.size();
                        ArrayList arrayList6 = this.F1;
                        if (i4 >= size) {
                            arrayList6.add(bnVar3);
                            break;
                        } else {
                            if (((bn) arrayList6.get(i4)).c(false).equals(bnVar3.c(false))) {
                                bnVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.E1.add(bnVar3);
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
                eo8 eo8Var = new eo8(this, parentActivity, parentActivity);
                eo8Var.setWillNotDraw(false);
                this.b = eo8Var;
                this.w0 = false;
                this.x0 = false;
                this.k1 = new up4((Object) this, (byte) 28);
                fo8 fo8Var = new fo8(this, parentActivity);
                this.l1 = fo8Var;
                fo8Var.setClipToPadding(false);
                fo8Var.setVerticalScrollBarEnabled(false);
                eo8Var.addView(fo8Var, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.m1 = linearLayout;
                linearLayout.setOrientation(1);
                fo8Var.addView(linearLayout, mgf.x(-1, -1, 51));
                fo8Var.setOnScrollChangeListener(new co8(this));
                i = this.x1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup z = this.k1.z(parentActivity, i2);
                    this.m1.addView(z, mgf.o(-1, -2));
                    if ((i2 >= this.y1 && i2 < this.z1) || (i2 >= this.A1 && i2 < this.B1)) {
                        z.setBackgroundDrawable(l8c.L0(false));
                        z.setOnClickListener(new wf((Object) this, i2, (Object) z, (byte) 12));
                        z.setOnLongClickListener(new View.OnLongClickListener() { // from class: do8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                bn bnVar4;
                                mo8 mo8Var = mo8.this;
                                int i7 = i2;
                                h8c h8cVar2 = h8cVar;
                                Activity activity = parentActivity;
                                int i8 = mo8Var.y1;
                                if (i7 < i8 || i7 >= mo8Var.z1) {
                                    int i9 = mo8Var.A1;
                                    bnVar4 = (i7 < i9 || i7 >= mo8Var.B1) ? null : (bn) mo8Var.E1.get(i7 - i9);
                                } else {
                                    bnVar4 = (bn) mo8Var.F1.get(i7 - i8);
                                }
                                if (bnVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", bnVar4.c(false)));
                                if (d61.a(mo8Var.r1)) {
                                    if (bnVar4.c == 3) {
                                        new d61((FrameLayout) mo8Var.b, h8cVar2).k(false).j();
                                        return true;
                                    }
                                    o51 o51Var = new o51(activity, h8cVar2);
                                    int i10 = bnVar4.c;
                                    vj6 vj6Var = o51Var.b;
                                    if (i10 == 0) {
                                        vj6Var.setText(xo6.M0(2131746857, null));
                                        o51Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        vj6Var.setText(xo6.M0(2131751126, null));
                                        o51Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        vj6Var.setText(xo6.M0(2131743640, null));
                                        o51Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (cn.G3()) {
                                        w51.f((FrameLayout) mo8Var.b, o51Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                go8 go8Var = new go8(this, parentActivity);
                this.n1 = go8Var;
                n9c.h(l8c.b5, h8cVar, go8Var);
                go8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = l8c.d5;
                n9c.l(go8Var, 1, i7, h8cVar);
                n9c.l(go8Var, 3, l8c.C5, h8cVar);
                n9c.l(go8Var, 5, i7, h8cVar);
                go8Var.setOccupyStatusBar(false);
                go8Var.setAlpha(0.0f);
                if (this.C1) {
                    go8Var.setTitle(xo6.M0(2131745013, null));
                } else {
                    go8Var.setTitle(xo6.M0(2131754442, null));
                }
                this.b.addView(go8Var, mgf.c(-2.0f, -1));
                go8Var.setActionBarMenuOnItemClick(new ho8(this));
                View view = new View(parentActivity);
                this.o1 = view;
                view.setAlpha(0.0f);
                int i8 = l8c.P5;
                n9c.h(i8, h8cVar, view);
                this.b.addView(view, mgf.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.p1 = view2;
                n9c.h(i8, h8cVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, mgf.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.q1 = textView;
                textView.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(l8c.u0(l8c.Bi, this.K0));
                textView.setTextSize(1, 14.0f);
                if (this.C1) {
                    textView.setText(xo6.M0(2131745013, null));
                } else {
                    textView.setText(xo6.M0(2131754442, null));
                }
                textView.setTypeface(cn.o());
                int M = cn.M(8.0f);
                int i9 = l8c.xi;
                int u0 = l8c.u0(i9, this.K0);
                int i10 = l8c.zi;
                int u02 = l8c.u0(i10, this.K0);
                l4a h0 = l8c.h0(M, M, M, M, u0, u02, u02);
                j9c M2 = n9c.M(i9);
                j9c M3 = n9c.M(i10);
                textView.setBackground(h0);
                n9c.j(textView, h0, M2, M3, h8cVar);
                eo8Var.addView(textView, mgf.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new r46(this, h8cVar, (byte) 23));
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
        eo8 eo8Var2 = new eo8(this, parentActivity2, parentActivity2);
        eo8Var2.setWillNotDraw(false);
        this.b = eo8Var2;
        this.w0 = false;
        this.x0 = false;
        this.k1 = new up4((Object) this, (byte) 28);
        fo8 fo8Var2 = new fo8(this, parentActivity2);
        this.l1 = fo8Var2;
        fo8Var2.setClipToPadding(false);
        fo8Var2.setVerticalScrollBarEnabled(false);
        eo8Var2.addView(fo8Var2, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.m1 = linearLayout2;
        linearLayout2.setOrientation(1);
        fo8Var2.addView(linearLayout2, mgf.x(-1, -1, 51));
        fo8Var2.setOnScrollChangeListener(new co8(this));
        i = this.x1;
        while (i2 < i) {
        }
        go8 go8Var2 = new go8(this, parentActivity2);
        this.n1 = go8Var2;
        n9c.h(l8c.b5, h8cVar, go8Var2);
        go8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = l8c.d5;
        n9c.l(go8Var2, 1, i72, h8cVar);
        n9c.l(go8Var2, 3, l8c.C5, h8cVar);
        n9c.l(go8Var2, 5, i72, h8cVar);
        go8Var2.setOccupyStatusBar(false);
        go8Var2.setAlpha(0.0f);
        if (this.C1) {
        }
        this.b.addView(go8Var2, mgf.c(-2.0f, -1));
        go8Var2.setActionBarMenuOnItemClick(new ho8(this));
        View view3 = new View(parentActivity2);
        this.o1 = view3;
        view3.setAlpha(0.0f);
        int i82 = l8c.P5;
        n9c.h(i82, h8cVar, view3);
        this.b.addView(view3, mgf.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.p1 = view22;
        n9c.h(i82, h8cVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, mgf.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.q1 = textView2;
        textView2.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(l8c.u0(l8c.Bi, this.K0));
        textView2.setTextSize(1, 14.0f);
        if (this.C1) {
        }
        textView2.setTypeface(cn.o());
        int M4 = cn.M(8.0f);
        int i92 = l8c.xi;
        int u03 = l8c.u0(i92, this.K0);
        int i102 = l8c.zi;
        int u022 = l8c.u0(i102, this.K0);
        l4a h02 = l8c.h0(M4, M4, M4, M4, u03, u022, u022);
        j9c M22 = n9c.M(i92);
        j9c M32 = n9c.M(i102);
        textView2.setBackground(h02);
        n9c.j(textView2, h02, M22, M32, h8cVar);
        eo8Var2.addView(textView2, mgf.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new r46(this, h8cVar, (byte) 23));
    }

    @Override // i01
    public final boolean A() {
        return false;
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
        fo8 fo8Var = this.l1;
        View childAt = fo8Var.getChildAt(0);
        int top = childAt.getTop() - fo8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        go8 go8Var = this.n1;
        Object tag = go8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                go8Var.setTag(num);
                animatorSet = this.v1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.v1 = null;
                }
                View view = this.o1;
                if (z) {
                    go8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.v1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.v1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(go8Var, (Property<go8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.v1.addListener(new jo8(this, (byte) 0));
                    this.v1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            go8Var.setTag(num);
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
        fo8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - fo8Var.getScrollY() > fo8Var.getMeasuredHeight();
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
        this.w1.addListener(new jo8(this, (byte) 1));
        this.w1.start();
    }

    @Override // i01
    public final void l0() {
        super.l0();
        try {
            z0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void onStart() {
        super.onStart();
        w51.a((FrameLayout) this.b, new f10((byte) 10));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        w51.h((FrameLayout) this.b);
    }

    public final void z0() {
        TextView textView = this.q1;
        if (textView != null) {
            int u0 = l8c.u0(l8c.Bi, this.K0);
            if (!textView.isEnabled()) {
                u0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }
}

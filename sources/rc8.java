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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rc8 extends ly0 {
    public static final /* synthetic */ int E1 = 0;
    public b42 A1;
    public final ArrayList B1;
    public final ArrayList C1;
    public final TLRPC.TL_userContact_old2 D1;
    public final gj4 h1;
    public final kc8 i1;
    public final LinearLayout j1;
    public final lc8 k1;
    public final View l1;
    public final View m1;
    public final TextView n1;
    public final e o1;
    public boolean p1;
    public final Paint q1;
    public int r1;
    public AnimatorSet s1;
    public AnimatorSet t1;
    public final int u1;
    public final int v1;
    public final int w1;
    public final int x1;
    public final int y1;
    public final boolean z1;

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
    public rc8(e eVar, gx2 gx2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final stb stbVar) {
        super(1, stbVar, (Context) eVar.getParentActivity(), false);
        ArrayList e2;
        ArrayList<TLRPC.RestrictionReason> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        final int i2;
        this.q1 = new Paint(1);
        this.B1 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        this.C1 = arrayList4;
        String str4 = str2;
        String str5 = str3;
        String m = jx2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            e2 = pl.e2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            e2 = pl.e2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.z1 = true;
        } else {
            if (str != null) {
                ol olVar = new ol();
                olVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                olVar.b = concat;
                olVar.a.add(concat);
                arrayList4.add(olVar);
                this.z1 = true;
            } else {
                String str6 = gx2Var.b;
                if (str6 != null) {
                    e2 = pl.e2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    ol olVar2 = new ol();
                    olVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + gx2Var.m.phone;
                    olVar2.b = str7;
                    olVar2.a.add(str7);
                    arrayList4.add(olVar2);
                }
            }
            e2 = null;
        }
        TLRPC.User user2 = (user != null || gx2Var == null) ? user : gx2Var.m;
        if (e2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                ol olVar3 = (ol) arrayList5.get(i3);
                if (olVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.C1.size();
                        ArrayList arrayList6 = this.C1;
                        if (i4 >= size) {
                            arrayList6.add(olVar3);
                            break;
                        } else {
                            if (((ol) arrayList6.get(i4)).c(false).equals(olVar3.c(false))) {
                                olVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.B1.add(olVar3);
                }
            }
            if (!e2.isEmpty()) {
                TLRPC.User user3 = (TLRPC.User) e2.get(0);
                arrayList = user3.restriction_reason;
                if (TextUtils.isEmpty(str4)) {
                    String str8 = user3.first_name;
                    str5 = user3.last_name;
                    str4 = str8;
                }
                TLRPC.TL_userContact_old2 tL_userContact_old2 = new TLRPC.TL_userContact_old2();
                this.D1 = tL_userContact_old2;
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
                this.o1 = eVar;
                final Activity parentActivity = eVar.getParentActivity();
                arrayList2 = this.B1;
                this.u1 = 1;
                arrayList3 = this.C1;
                if (arrayList3.size() <= 1 || !arrayList2.isEmpty()) {
                    if (arrayList3.isEmpty()) {
                        int i5 = this.u1;
                        this.v1 = i5;
                        int size2 = arrayList3.size() + i5;
                        this.u1 = size2;
                        this.w1 = size2;
                    } else {
                        this.v1 = -1;
                        this.w1 = -1;
                    }
                    if (arrayList2.isEmpty()) {
                        int i6 = this.u1;
                        this.x1 = i6;
                        int size3 = arrayList2.size() + i6;
                        this.u1 = size3;
                        this.y1 = size3;
                    } else {
                        this.x1 = -1;
                        this.y1 = -1;
                    }
                } else {
                    this.v1 = -1;
                    this.w1 = -1;
                    this.x1 = -1;
                    this.y1 = -1;
                }
                jc8 jc8Var = new jc8(this, parentActivity, parentActivity);
                jc8Var.setWillNotDraw(false);
                this.b = jc8Var;
                this.t0 = false;
                this.u0 = false;
                this.h1 = new gj4((Object) this, (byte) 23);
                kc8 kc8Var = new kc8(this, parentActivity);
                this.i1 = kc8Var;
                kc8Var.setClipToPadding(false);
                kc8Var.setVerticalScrollBarEnabled(false);
                jc8Var.addView(kc8Var, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.j1 = linearLayout;
                linearLayout.setOrientation(1);
                kc8Var.addView(linearLayout, sye.x(-1, -1, 51));
                kc8Var.setOnScrollChangeListener(new hc8(this));
                i = this.u1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup O = this.h1.O(parentActivity, i2);
                    this.j1.addView(O, sye.o(-1, -2));
                    if ((i2 >= this.v1 && i2 < this.w1) || (i2 >= this.x1 && i2 < this.y1)) {
                        O.setBackgroundDrawable(wtb.L0(false));
                        O.setOnClickListener(new ie((Object) this, i2, (Object) O, (byte) 12));
                        O.setOnLongClickListener(new View.OnLongClickListener() { // from class: ic8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                ol olVar4;
                                rc8 rc8Var = rc8.this;
                                int i7 = i2;
                                stb stbVar2 = stbVar;
                                Activity activity = parentActivity;
                                int i8 = rc8Var.v1;
                                if (i7 < i8 || i7 >= rc8Var.w1) {
                                    int i9 = rc8Var.x1;
                                    olVar4 = (i7 < i9 || i7 >= rc8Var.y1) ? null : (ol) rc8Var.B1.get(i7 - i9);
                                } else {
                                    olVar4 = (ol) rc8Var.C1.get(i7 - i8);
                                }
                                if (olVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", olVar4.c(false)));
                                if (c41.a(rc8Var.o1)) {
                                    if (olVar4.c == 3) {
                                        new c41((FrameLayout) rc8Var.b, stbVar2).k(false).j();
                                        return true;
                                    }
                                    m31 m31Var = new m31(activity, stbVar2);
                                    int i10 = olVar4.c;
                                    oa6 oa6Var = m31Var.b;
                                    if (i10 == 0) {
                                        oa6Var.setText(qf6.M0(2131747009, null));
                                        m31Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        oa6Var.setText(qf6.M0(2131751160, null));
                                        m31Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        oa6Var.setText(qf6.M0(2131743830, null));
                                        m31Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (pl.E3()) {
                                        u31.f((FrameLayout) rc8Var.b, m31Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                lc8 lc8Var = new lc8(this, parentActivity);
                this.k1 = lc8Var;
                uub.h(wtb.h5, stbVar, lc8Var);
                lc8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = wtb.j5;
                uub.l(lc8Var, 1, i7, stbVar);
                uub.l(lc8Var, 3, wtb.I5, stbVar);
                uub.l(lc8Var, 5, i7, stbVar);
                lc8Var.setOccupyStatusBar(false);
                lc8Var.setAlpha(0.0f);
                if (this.z1) {
                    lc8Var.setTitle(qf6.M0(2131745172, null));
                } else {
                    lc8Var.setTitle(qf6.M0(2131754442, null));
                }
                this.b.addView(lc8Var, sye.c(-2.0f, -1));
                lc8Var.setActionBarMenuOnItemClick(new mc8(this));
                View view = new View(parentActivity);
                this.l1 = view;
                view.setAlpha(0.0f);
                int i8 = wtb.V5;
                uub.h(i8, stbVar, view);
                this.b.addView(view, sye.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.m1 = view2;
                uub.h(i8, stbVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, sye.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(wtb.v0(wtb.Ji, this.H0));
                textView.setTextSize(1, 14.0f);
                if (this.z1) {
                    textView.setText(qf6.M0(2131745172, null));
                } else {
                    textView.setText(qf6.M0(2131754442, null));
                }
                textView.setTypeface(pl.o());
                int M = pl.M(8.0f);
                int i9 = wtb.Fi;
                int v0 = wtb.v0(i9, this.H0);
                int i10 = wtb.Hi;
                int v02 = wtb.v0(i10, this.H0);
                fg0 i0 = wtb.i0(M, M, M, M, v0, v02, v02);
                qub M2 = uub.M(i9);
                qub M3 = uub.M(i10);
                textView.setBackground(i0);
                uub.j(textView, i0, M2, M3, stbVar);
                jc8Var.addView(textView, sye.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new sz5(this, stbVar, (byte) 20));
            }
        }
        arrayList = null;
        TLRPC.TL_userContact_old2 tL_userContact_old22 = new TLRPC.TL_userContact_old2();
        this.D1 = tL_userContact_old22;
        if (user2 == null) {
        }
        this.o1 = eVar;
        final Activity parentActivity2 = eVar.getParentActivity();
        arrayList2 = this.B1;
        this.u1 = 1;
        arrayList3 = this.C1;
        if (arrayList3.size() <= 1) {
        }
        if (arrayList3.isEmpty()) {
        }
        if (arrayList2.isEmpty()) {
        }
        jc8 jc8Var2 = new jc8(this, parentActivity2, parentActivity2);
        jc8Var2.setWillNotDraw(false);
        this.b = jc8Var2;
        this.t0 = false;
        this.u0 = false;
        this.h1 = new gj4((Object) this, (byte) 23);
        kc8 kc8Var2 = new kc8(this, parentActivity2);
        this.i1 = kc8Var2;
        kc8Var2.setClipToPadding(false);
        kc8Var2.setVerticalScrollBarEnabled(false);
        jc8Var2.addView(kc8Var2, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.j1 = linearLayout2;
        linearLayout2.setOrientation(1);
        kc8Var2.addView(linearLayout2, sye.x(-1, -1, 51));
        kc8Var2.setOnScrollChangeListener(new hc8(this));
        i = this.u1;
        while (i2 < i) {
        }
        lc8 lc8Var2 = new lc8(this, parentActivity2);
        this.k1 = lc8Var2;
        uub.h(wtb.h5, stbVar, lc8Var2);
        lc8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = wtb.j5;
        uub.l(lc8Var2, 1, i72, stbVar);
        uub.l(lc8Var2, 3, wtb.I5, stbVar);
        uub.l(lc8Var2, 5, i72, stbVar);
        lc8Var2.setOccupyStatusBar(false);
        lc8Var2.setAlpha(0.0f);
        if (this.z1) {
        }
        this.b.addView(lc8Var2, sye.c(-2.0f, -1));
        lc8Var2.setActionBarMenuOnItemClick(new mc8(this));
        View view3 = new View(parentActivity2);
        this.l1 = view3;
        view3.setAlpha(0.0f);
        int i82 = wtb.V5;
        uub.h(i82, stbVar, view3);
        this.b.addView(view3, sye.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.m1 = view22;
        uub.h(i82, stbVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, sye.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.n1 = textView2;
        textView2.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(wtb.v0(wtb.Ji, this.H0));
        textView2.setTextSize(1, 14.0f);
        if (this.z1) {
        }
        textView2.setTypeface(pl.o());
        int M4 = pl.M(8.0f);
        int i92 = wtb.Fi;
        int v03 = wtb.v0(i92, this.H0);
        int i102 = wtb.Hi;
        int v022 = wtb.v0(i102, this.H0);
        fg0 i02 = wtb.i0(M4, M4, M4, M4, v03, v022, v022);
        qub M22 = uub.M(i92);
        qub M32 = uub.M(i102);
        textView2.setBackground(i02);
        uub.j(textView2, i02, M22, M32, stbVar);
        jc8Var2.addView(textView2, sye.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new sz5(this, stbVar, (byte) 20));
    }

    @Override // ly0
    public final void l0() {
        super.l0();
        try {
            y0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        u31.a((FrameLayout) this.b, new oz((byte) 11));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        u31.h((FrameLayout) this.b);
    }

    public final void y0() {
        TextView textView = this.n1;
        if (textView != null) {
            int v0 = wtb.v0(wtb.Ji, this.H0);
            if (!textView.isEnabled()) {
                v0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != v0) {
                textView.setTextColor(v0);
            }
        }
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(boolean z) {
        Integer num;
        AnimatorSet animatorSet;
        Integer num2 = 1;
        kc8 kc8Var = this.i1;
        View childAt = kc8Var.getChildAt(0);
        int top = childAt.getTop() - kc8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        lc8 lc8Var = this.k1;
        Object tag = lc8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                lc8Var.setTag(num);
                animatorSet = this.s1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.s1 = null;
                }
                View view = this.l1;
                if (z) {
                    lc8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.s1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.s1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(lc8Var, (Property<lc8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.s1.addListener(new oc8(this, (byte) 0));
                    this.s1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            lc8Var.setTag(num);
            animatorSet = this.s1;
            if (animatorSet != null) {
            }
            View view2 = this.l1;
            if (z) {
            }
        }
        if (this.r1 != top) {
            this.r1 = top;
            this.b.invalidate();
        }
        childAt.getBottom();
        kc8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - kc8Var.getScrollY() > kc8Var.getMeasuredHeight();
        View view3 = this.m1;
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
        AnimatorSet animatorSet4 = this.t1;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
            this.t1 = null;
        }
        if (!z) {
            view3.setAlpha(z3 ? 1.0f : 0.0f);
            return;
        }
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.t1 = animatorSet5;
        animatorSet5.setDuration(180L);
        this.t1.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.ALPHA, z3 ? 1.0f : 0.0f));
        this.t1.addListener(new oc8(this, (byte) 1));
        this.t1.start();
    }
}

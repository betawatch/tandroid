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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cf8 extends vy0 {
    public static final /* synthetic */ int E1 = 0;
    public f42 A1;
    public final ArrayList B1;
    public final ArrayList C1;
    public final TLRPC.TL_userContact_old2 D1;
    public final av4 h1;
    public final ve8 i1;
    public final LinearLayout j1;
    public final we8 k1;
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
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cf8(e eVar, mx2 mx2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final ewb ewbVar) {
        super(1, ewbVar, (Context) eVar.getParentActivity(), false);
        ArrayList f2;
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
        String m = px2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            f2 = am.f2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            f2 = am.f2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.z1 = true;
        } else {
            if (str != null) {
                zl zlVar = new zl();
                zlVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                zlVar.b = concat;
                zlVar.a.add(concat);
                arrayList4.add(zlVar);
                this.z1 = true;
            } else {
                String str6 = mx2Var.b;
                if (str6 != null) {
                    f2 = am.f2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    zl zlVar2 = new zl();
                    zlVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + mx2Var.m.phone;
                    zlVar2.b = str7;
                    zlVar2.a.add(str7);
                    arrayList4.add(zlVar2);
                }
            }
            f2 = null;
        }
        TLRPC.User user2 = (user != null || mx2Var == null) ? user : mx2Var.m;
        if (f2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                zl zlVar3 = (zl) arrayList5.get(i3);
                if (zlVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.C1.size();
                        ArrayList arrayList6 = this.C1;
                        if (i4 >= size) {
                            arrayList6.add(zlVar3);
                            break;
                        } else {
                            if (((zl) arrayList6.get(i4)).c(false).equals(zlVar3.c(false))) {
                                zlVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.B1.add(zlVar3);
                }
            }
            if (!f2.isEmpty()) {
                TLRPC.User user3 = (TLRPC.User) f2.get(0);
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
                ue8 ue8Var = new ue8(this, parentActivity, parentActivity);
                ue8Var.setWillNotDraw(false);
                this.b = ue8Var;
                this.t0 = false;
                this.u0 = false;
                this.h1 = new av4(this);
                ve8 ve8Var = new ve8(this, parentActivity);
                this.i1 = ve8Var;
                ve8Var.setClipToPadding(false);
                ve8Var.setVerticalScrollBarEnabled(false);
                ue8Var.addView(ve8Var, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.j1 = linearLayout;
                linearLayout.setOrientation(1);
                ve8Var.addView(linearLayout, b1f.x(-1, -1, 51));
                ve8Var.setOnScrollChangeListener(new se8(this));
                i = this.u1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup T = this.h1.T(parentActivity, i2);
                    this.j1.addView(T, b1f.o(-1, -2));
                    if ((i2 >= this.v1 && i2 < this.w1) || (i2 >= this.x1 && i2 < this.y1)) {
                        T.setBackgroundDrawable(jwb.M0(false));
                        T.setOnClickListener(new te((Object) this, i2, (Object) T, (byte) 12));
                        T.setOnLongClickListener(new View.OnLongClickListener() { // from class: te8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                zl zlVar4;
                                cf8 cf8Var = cf8.this;
                                int i7 = i2;
                                ewb ewbVar2 = ewbVar;
                                Activity activity = parentActivity;
                                int i8 = cf8Var.v1;
                                if (i7 < i8 || i7 >= cf8Var.w1) {
                                    int i9 = cf8Var.x1;
                                    zlVar4 = (i7 < i9 || i7 >= cf8Var.y1) ? null : (zl) cf8Var.B1.get(i7 - i9);
                                } else {
                                    zlVar4 = (zl) cf8Var.C1.get(i7 - i8);
                                }
                                if (zlVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zlVar4.c(false)));
                                if (m41.a(cf8Var.o1)) {
                                    if (zlVar4.c == 3) {
                                        new m41((FrameLayout) cf8Var.b, ewbVar2).k(false).j();
                                        return true;
                                    }
                                    w31 w31Var = new w31(activity, ewbVar2);
                                    int i10 = zlVar4.c;
                                    hc6 hc6Var = w31Var.b;
                                    if (i10 == 0) {
                                        hc6Var.setText(jh6.M0(2131746953, null));
                                        w31Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        hc6Var.setText(jh6.M0(2131751162, null));
                                        w31Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        hc6Var.setText(jh6.M0(2131743766, null));
                                        w31Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (am.F3()) {
                                        e41.f((FrameLayout) cf8Var.b, w31Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                we8 we8Var = new we8(this, parentActivity);
                this.k1 = we8Var;
                hxb.h(jwb.h5, ewbVar, we8Var);
                we8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = jwb.j5;
                hxb.l(we8Var, 1, i7, ewbVar);
                hxb.l(we8Var, 3, jwb.I5, ewbVar);
                hxb.l(we8Var, 5, i7, ewbVar);
                we8Var.setOccupyStatusBar(false);
                we8Var.setAlpha(0.0f);
                if (this.z1) {
                    we8Var.setTitle(jh6.M0(2131745110, null));
                } else {
                    we8Var.setTitle(jh6.M0(2131754442, null));
                }
                this.b.addView(we8Var, b1f.c(-2.0f, -1));
                we8Var.setActionBarMenuOnItemClick(new xe8(this));
                View view = new View(parentActivity);
                this.l1 = view;
                view.setAlpha(0.0f);
                int i8 = jwb.V5;
                hxb.h(i8, ewbVar, view);
                this.b.addView(view, b1f.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.m1 = view2;
                hxb.h(i8, ewbVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, b1f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(jwb.w0(jwb.Hi, this.H0));
                textView.setTextSize(1, 14.0f);
                if (this.z1) {
                    textView.setText(jh6.M0(2131745110, null));
                } else {
                    textView.setText(jh6.M0(2131754442, null));
                }
                textView.setTypeface(am.o());
                int M = am.M(8.0f);
                int i9 = jwb.Di;
                int w0 = jwb.w0(i9, this.H0);
                int i10 = jwb.Fi;
                int w02 = jwb.w0(i10, this.H0);
                pg0 i0 = jwb.i0(M, M, M, M, w0, w02, w02);
                dxb M2 = hxb.M(i9);
                dxb M3 = hxb.M(i10);
                textView.setBackground(i0);
                hxb.j(textView, i0, M2, M3, ewbVar);
                ue8Var.addView(textView, b1f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new gx5(this, ewbVar, (byte) 23));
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
        ue8 ue8Var2 = new ue8(this, parentActivity2, parentActivity2);
        ue8Var2.setWillNotDraw(false);
        this.b = ue8Var2;
        this.t0 = false;
        this.u0 = false;
        this.h1 = new av4(this);
        ve8 ve8Var2 = new ve8(this, parentActivity2);
        this.i1 = ve8Var2;
        ve8Var2.setClipToPadding(false);
        ve8Var2.setVerticalScrollBarEnabled(false);
        ue8Var2.addView(ve8Var2, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.j1 = linearLayout2;
        linearLayout2.setOrientation(1);
        ve8Var2.addView(linearLayout2, b1f.x(-1, -1, 51));
        ve8Var2.setOnScrollChangeListener(new se8(this));
        i = this.u1;
        while (i2 < i) {
        }
        we8 we8Var2 = new we8(this, parentActivity2);
        this.k1 = we8Var2;
        hxb.h(jwb.h5, ewbVar, we8Var2);
        we8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = jwb.j5;
        hxb.l(we8Var2, 1, i72, ewbVar);
        hxb.l(we8Var2, 3, jwb.I5, ewbVar);
        hxb.l(we8Var2, 5, i72, ewbVar);
        we8Var2.setOccupyStatusBar(false);
        we8Var2.setAlpha(0.0f);
        if (this.z1) {
        }
        this.b.addView(we8Var2, b1f.c(-2.0f, -1));
        we8Var2.setActionBarMenuOnItemClick(new xe8(this));
        View view3 = new View(parentActivity2);
        this.l1 = view3;
        view3.setAlpha(0.0f);
        int i82 = jwb.V5;
        hxb.h(i82, ewbVar, view3);
        this.b.addView(view3, b1f.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.m1 = view22;
        hxb.h(i82, ewbVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, b1f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.n1 = textView2;
        textView2.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(jwb.w0(jwb.Hi, this.H0));
        textView2.setTextSize(1, 14.0f);
        if (this.z1) {
        }
        textView2.setTypeface(am.o());
        int M4 = am.M(8.0f);
        int i92 = jwb.Di;
        int w03 = jwb.w0(i92, this.H0);
        int i102 = jwb.Fi;
        int w022 = jwb.w0(i102, this.H0);
        pg0 i02 = jwb.i0(M4, M4, M4, M4, w03, w022, w022);
        dxb M22 = hxb.M(i92);
        dxb M32 = hxb.M(i102);
        textView2.setBackground(i02);
        hxb.j(textView2, i02, M22, M32, ewbVar);
        ue8Var2.addView(textView2, b1f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new gx5(this, ewbVar, (byte) 23));
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            y0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        e41.a((FrameLayout) this.b, new yz((byte) 11));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        e41.h((FrameLayout) this.b);
    }

    public final void y0() {
        TextView textView = this.n1;
        if (textView != null) {
            int w0 = jwb.w0(jwb.Hi, this.H0);
            if (!textView.isEnabled()) {
                w0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != w0) {
                textView.setTextColor(w0);
            }
        }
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
        ve8 ve8Var = this.i1;
        View childAt = ve8Var.getChildAt(0);
        int top = childAt.getTop() - ve8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        we8 we8Var = this.k1;
        Object tag = we8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                we8Var.setTag(num);
                animatorSet = this.s1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.s1 = null;
                }
                View view = this.l1;
                if (z) {
                    we8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.s1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.s1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(we8Var, (Property<we8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.s1.addListener(new ze8(this, (byte) 0));
                    this.s1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            we8Var.setTag(num);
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
        ve8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - ve8Var.getScrollY() > ve8Var.getMeasuredHeight();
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
        this.t1.addListener(new ze8(this, (byte) 1));
        this.t1.start();
    }
}

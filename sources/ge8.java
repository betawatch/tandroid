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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ge8 extends qy0 {
    public static final /* synthetic */ int E1 = 0;
    public f42 A1;
    public final ArrayList B1;
    public final ArrayList C1;
    public final TLRPC.TL_userContact_old2 D1;
    public final pm4 h1;
    public final zd8 i1;
    public final LinearLayout j1;
    public final ae8 k1;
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
    public ge8(e eVar, kx2 kx2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final nvb nvbVar) {
        super(1, nvbVar, (Context) eVar.getParentActivity(), false);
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
        String m = nx2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            e2 = ul.e2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            e2 = ul.e2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.z1 = true;
        } else {
            if (str != null) {
                tl tlVar = new tl();
                tlVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                tlVar.b = concat;
                tlVar.a.add(concat);
                arrayList4.add(tlVar);
                this.z1 = true;
            } else {
                String str6 = kx2Var.b;
                if (str6 != null) {
                    e2 = ul.e2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    tl tlVar2 = new tl();
                    tlVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + kx2Var.m.phone;
                    tlVar2.b = str7;
                    tlVar2.a.add(str7);
                    arrayList4.add(tlVar2);
                }
            }
            e2 = null;
        }
        TLRPC.User user2 = (user != null || kx2Var == null) ? user : kx2Var.m;
        if (e2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                tl tlVar3 = (tl) arrayList5.get(i3);
                if (tlVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.C1.size();
                        ArrayList arrayList6 = this.C1;
                        if (i4 >= size) {
                            arrayList6.add(tlVar3);
                            break;
                        } else {
                            if (((tl) arrayList6.get(i4)).c(false).equals(tlVar3.c(false))) {
                                tlVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.B1.add(tlVar3);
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
                yd8 yd8Var = new yd8(this, parentActivity, parentActivity);
                yd8Var.setWillNotDraw(false);
                this.b = yd8Var;
                this.t0 = false;
                this.u0 = false;
                this.h1 = new pm4(this);
                zd8 zd8Var = new zd8(this, parentActivity);
                this.i1 = zd8Var;
                zd8Var.setClipToPadding(false);
                zd8Var.setVerticalScrollBarEnabled(false);
                yd8Var.addView(zd8Var, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.j1 = linearLayout;
                linearLayout.setOrientation(1);
                zd8Var.addView(linearLayout, n0f.x(-1, -1, 51));
                zd8Var.setOnScrollChangeListener(new wd8(this));
                i = this.u1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup T = this.h1.T(parentActivity, i2);
                    this.j1.addView(T, n0f.o(-1, -2));
                    if ((i2 >= this.v1 && i2 < this.w1) || (i2 >= this.x1 && i2 < this.y1)) {
                        T.setBackgroundDrawable(svb.M0(false));
                        T.setOnClickListener(new oe((Object) this, i2, (Object) T, (byte) 12));
                        T.setOnLongClickListener(new View.OnLongClickListener() { // from class: xd8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                tl tlVar4;
                                ge8 ge8Var = ge8.this;
                                int i7 = i2;
                                nvb nvbVar2 = nvbVar;
                                Activity activity = parentActivity;
                                int i8 = ge8Var.v1;
                                if (i7 < i8 || i7 >= ge8Var.w1) {
                                    int i9 = ge8Var.x1;
                                    tlVar4 = (i7 < i9 || i7 >= ge8Var.y1) ? null : (tl) ge8Var.B1.get(i7 - i9);
                                } else {
                                    tlVar4 = (tl) ge8Var.C1.get(i7 - i8);
                                }
                                if (tlVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tlVar4.c(false)));
                                if (h41.a(ge8Var.o1)) {
                                    if (tlVar4.c == 3) {
                                        new h41((FrameLayout) ge8Var.b, nvbVar2).k(false).j();
                                        return true;
                                    }
                                    r31 r31Var = new r31(activity, nvbVar2);
                                    int i10 = tlVar4.c;
                                    db6 db6Var = r31Var.b;
                                    if (i10 == 0) {
                                        db6Var.setText(fg6.M0(2131746970, null));
                                        r31Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        db6Var.setText(fg6.M0(2131751161, null));
                                        r31Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        db6Var.setText(fg6.M0(2131743789, null));
                                        r31Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (ul.E3()) {
                                        z31.f((FrameLayout) ge8Var.b, r31Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                ae8 ae8Var = new ae8(this, parentActivity);
                this.k1 = ae8Var;
                qwb.h(svb.h5, nvbVar, ae8Var);
                ae8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = svb.j5;
                qwb.l(ae8Var, 1, i7, nvbVar);
                qwb.l(ae8Var, 3, svb.I5, nvbVar);
                qwb.l(ae8Var, 5, i7, nvbVar);
                ae8Var.setOccupyStatusBar(false);
                ae8Var.setAlpha(0.0f);
                if (this.z1) {
                    ae8Var.setTitle(fg6.M0(2131745133, null));
                } else {
                    ae8Var.setTitle(fg6.M0(2131754442, null));
                }
                this.b.addView(ae8Var, n0f.c(-2.0f, -1));
                ae8Var.setActionBarMenuOnItemClick(new be8(this));
                View view = new View(parentActivity);
                this.l1 = view;
                view.setAlpha(0.0f);
                int i8 = svb.V5;
                qwb.h(i8, nvbVar, view);
                this.b.addView(view, n0f.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.m1 = view2;
                qwb.h(i8, nvbVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, n0f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(svb.w0(svb.Hi, this.H0));
                textView.setTextSize(1, 14.0f);
                if (this.z1) {
                    textView.setText(fg6.M0(2131745133, null));
                } else {
                    textView.setText(fg6.M0(2131754442, null));
                }
                textView.setTypeface(ul.o());
                int M = ul.M(8.0f);
                int i9 = svb.Di;
                int w0 = svb.w0(i9, this.H0);
                int i10 = svb.Fi;
                int w02 = svb.w0(i10, this.H0);
                kg0 i0 = svb.i0(M, M, M, M, w0, w02, w02);
                mwb M2 = qwb.M(i9);
                mwb M3 = qwb.M(i10);
                textView.setBackground(i0);
                qwb.j(textView, i0, M2, M3, nvbVar);
                yd8Var.addView(textView, n0f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new hy5(this, nvbVar, (byte) 21));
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
        yd8 yd8Var2 = new yd8(this, parentActivity2, parentActivity2);
        yd8Var2.setWillNotDraw(false);
        this.b = yd8Var2;
        this.t0 = false;
        this.u0 = false;
        this.h1 = new pm4(this);
        zd8 zd8Var2 = new zd8(this, parentActivity2);
        this.i1 = zd8Var2;
        zd8Var2.setClipToPadding(false);
        zd8Var2.setVerticalScrollBarEnabled(false);
        yd8Var2.addView(zd8Var2, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.j1 = linearLayout2;
        linearLayout2.setOrientation(1);
        zd8Var2.addView(linearLayout2, n0f.x(-1, -1, 51));
        zd8Var2.setOnScrollChangeListener(new wd8(this));
        i = this.u1;
        while (i2 < i) {
        }
        ae8 ae8Var2 = new ae8(this, parentActivity2);
        this.k1 = ae8Var2;
        qwb.h(svb.h5, nvbVar, ae8Var2);
        ae8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = svb.j5;
        qwb.l(ae8Var2, 1, i72, nvbVar);
        qwb.l(ae8Var2, 3, svb.I5, nvbVar);
        qwb.l(ae8Var2, 5, i72, nvbVar);
        ae8Var2.setOccupyStatusBar(false);
        ae8Var2.setAlpha(0.0f);
        if (this.z1) {
        }
        this.b.addView(ae8Var2, n0f.c(-2.0f, -1));
        ae8Var2.setActionBarMenuOnItemClick(new be8(this));
        View view3 = new View(parentActivity2);
        this.l1 = view3;
        view3.setAlpha(0.0f);
        int i82 = svb.V5;
        qwb.h(i82, nvbVar, view3);
        this.b.addView(view3, n0f.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.m1 = view22;
        qwb.h(i82, nvbVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, n0f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.n1 = textView2;
        textView2.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(svb.w0(svb.Hi, this.H0));
        textView2.setTextSize(1, 14.0f);
        if (this.z1) {
        }
        textView2.setTypeface(ul.o());
        int M4 = ul.M(8.0f);
        int i92 = svb.Di;
        int w03 = svb.w0(i92, this.H0);
        int i102 = svb.Fi;
        int w022 = svb.w0(i102, this.H0);
        kg0 i02 = svb.i0(M4, M4, M4, M4, w03, w022, w022);
        mwb M22 = qwb.M(i92);
        mwb M32 = qwb.M(i102);
        textView2.setBackground(i02);
        qwb.j(textView2, i02, M22, M32, nvbVar);
        yd8Var2.addView(textView2, n0f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new hy5(this, nvbVar, (byte) 21));
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        try {
            y0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        z31.a((FrameLayout) this.b, new tz((byte) 11));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        z31.h((FrameLayout) this.b);
    }

    public final void y0() {
        TextView textView = this.n1;
        if (textView != null) {
            int w0 = svb.w0(svb.Hi, this.H0);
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
        zd8 zd8Var = this.i1;
        View childAt = zd8Var.getChildAt(0);
        int top = childAt.getTop() - zd8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        ae8 ae8Var = this.k1;
        Object tag = ae8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                ae8Var.setTag(num);
                animatorSet = this.s1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.s1 = null;
                }
                View view = this.l1;
                if (z) {
                    ae8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.s1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.s1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(ae8Var, (Property<ae8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.s1.addListener(new de8(this, (byte) 0));
                    this.s1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            ae8Var.setTag(num);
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
        zd8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - zd8Var.getScrollY() > zd8Var.getMeasuredHeight();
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
        this.t1.addListener(new de8(this, (byte) 1));
        this.t1.start();
    }
}

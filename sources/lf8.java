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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lf8 extends vy0 {
    public static final /* synthetic */ int E1 = 0;
    public j42 A1;
    public final ArrayList B1;
    public final ArrayList C1;
    public final TLRPC.TL_userContact_old2 D1;
    public final cv4 h1;
    public final ef8 i1;
    public final LinearLayout j1;
    public final ff8 k1;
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
    public lf8(e eVar, px2 px2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final iwb iwbVar) {
        super(1, iwbVar, (Context) eVar.getParentActivity(), false);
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
        String m = sx2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            f2 = bm.f2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            f2 = bm.f2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.z1 = true;
        } else {
            if (str != null) {
                am amVar = new am();
                amVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                amVar.b = concat;
                amVar.a.add(concat);
                arrayList4.add(amVar);
                this.z1 = true;
            } else {
                String str6 = px2Var.b;
                if (str6 != null) {
                    f2 = bm.f2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    am amVar2 = new am();
                    amVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + px2Var.m.phone;
                    amVar2.b = str7;
                    amVar2.a.add(str7);
                    arrayList4.add(amVar2);
                }
            }
            f2 = null;
        }
        TLRPC.User user2 = (user != null || px2Var == null) ? user : px2Var.m;
        if (f2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                am amVar3 = (am) arrayList5.get(i3);
                if (amVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.C1.size();
                        ArrayList arrayList6 = this.C1;
                        if (i4 >= size) {
                            arrayList6.add(amVar3);
                            break;
                        } else {
                            if (((am) arrayList6.get(i4)).c(false).equals(amVar3.c(false))) {
                                amVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.B1.add(amVar3);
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
                df8 df8Var = new df8(this, parentActivity, parentActivity);
                df8Var.setWillNotDraw(false);
                this.b = df8Var;
                this.t0 = false;
                this.u0 = false;
                this.h1 = new cv4(this);
                ef8 ef8Var = new ef8(this, parentActivity);
                this.i1 = ef8Var;
                ef8Var.setClipToPadding(false);
                ef8Var.setVerticalScrollBarEnabled(false);
                df8Var.addView(ef8Var, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.j1 = linearLayout;
                linearLayout.setOrientation(1);
                ef8Var.addView(linearLayout, k1f.x(-1, -1, 51));
                ef8Var.setOnScrollChangeListener(new bf8(this));
                i = this.u1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup b0 = this.h1.b0(parentActivity, i2);
                    this.j1.addView(b0, k1f.o(-1, -2));
                    if ((i2 >= this.v1 && i2 < this.w1) || (i2 >= this.x1 && i2 < this.y1)) {
                        b0.setBackgroundDrawable(nwb.M0(false));
                        b0.setOnClickListener(new ue((Object) this, i2, (Object) b0, (byte) 12));
                        b0.setOnLongClickListener(new View.OnLongClickListener() { // from class: cf8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                am amVar4;
                                lf8 lf8Var = lf8.this;
                                int i7 = i2;
                                iwb iwbVar2 = iwbVar;
                                Activity activity = parentActivity;
                                int i8 = lf8Var.v1;
                                if (i7 < i8 || i7 >= lf8Var.w1) {
                                    int i9 = lf8Var.x1;
                                    amVar4 = (i7 < i9 || i7 >= lf8Var.y1) ? null : (am) lf8Var.B1.get(i7 - i9);
                                } else {
                                    amVar4 = (am) lf8Var.C1.get(i7 - i8);
                                }
                                if (amVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", amVar4.c(false)));
                                if (m41.a(lf8Var.o1)) {
                                    if (amVar4.c == 3) {
                                        new m41((FrameLayout) lf8Var.b, iwbVar2).k(false).j();
                                        return true;
                                    }
                                    w31 w31Var = new w31(activity, iwbVar2);
                                    int i10 = amVar4.c;
                                    ic6 ic6Var = w31Var.b;
                                    if (i10 == 0) {
                                        ic6Var.setText(kh6.M0(2131746961, null));
                                        w31Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        ic6Var.setText(kh6.M0(2131751161, null));
                                        w31Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        ic6Var.setText(kh6.M0(2131743780, null));
                                        w31Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (bm.F3()) {
                                        e41.f((FrameLayout) lf8Var.b, w31Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                ff8 ff8Var = new ff8(this, parentActivity);
                this.k1 = ff8Var;
                lxb.h(nwb.h5, iwbVar, ff8Var);
                ff8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = nwb.j5;
                lxb.l(ff8Var, 1, i7, iwbVar);
                lxb.l(ff8Var, 3, nwb.I5, iwbVar);
                lxb.l(ff8Var, 5, i7, iwbVar);
                ff8Var.setOccupyStatusBar(false);
                ff8Var.setAlpha(0.0f);
                if (this.z1) {
                    ff8Var.setTitle(kh6.M0(2131745124, null));
                } else {
                    ff8Var.setTitle(kh6.M0(2131754442, null));
                }
                this.b.addView(ff8Var, k1f.c(-2.0f, -1));
                ff8Var.setActionBarMenuOnItemClick(new gf8(this));
                View view = new View(parentActivity);
                this.l1 = view;
                view.setAlpha(0.0f);
                int i8 = nwb.V5;
                lxb.h(i8, iwbVar, view);
                this.b.addView(view, k1f.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.m1 = view2;
                lxb.h(i8, iwbVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, k1f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.n1 = textView;
                textView.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(nwb.w0(nwb.Hi, this.H0));
                textView.setTextSize(1, 14.0f);
                if (this.z1) {
                    textView.setText(kh6.M0(2131745124, null));
                } else {
                    textView.setText(kh6.M0(2131754442, null));
                }
                textView.setTypeface(bm.o());
                int M = bm.M(8.0f);
                int i9 = nwb.Di;
                int w0 = nwb.w0(i9, this.H0);
                int i10 = nwb.Fi;
                int w02 = nwb.w0(i10, this.H0);
                pg0 i0 = nwb.i0(M, M, M, M, w0, w02, w02);
                hxb M2 = lxb.M(i9);
                hxb M3 = lxb.M(i10);
                textView.setBackground(i0);
                lxb.j(textView, i0, M2, M3, iwbVar);
                df8Var.addView(textView, k1f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new ix5(this, iwbVar, (byte) 23));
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
        df8 df8Var2 = new df8(this, parentActivity2, parentActivity2);
        df8Var2.setWillNotDraw(false);
        this.b = df8Var2;
        this.t0 = false;
        this.u0 = false;
        this.h1 = new cv4(this);
        ef8 ef8Var2 = new ef8(this, parentActivity2);
        this.i1 = ef8Var2;
        ef8Var2.setClipToPadding(false);
        ef8Var2.setVerticalScrollBarEnabled(false);
        df8Var2.addView(ef8Var2, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.j1 = linearLayout2;
        linearLayout2.setOrientation(1);
        ef8Var2.addView(linearLayout2, k1f.x(-1, -1, 51));
        ef8Var2.setOnScrollChangeListener(new bf8(this));
        i = this.u1;
        while (i2 < i) {
        }
        ff8 ff8Var2 = new ff8(this, parentActivity2);
        this.k1 = ff8Var2;
        lxb.h(nwb.h5, iwbVar, ff8Var2);
        ff8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = nwb.j5;
        lxb.l(ff8Var2, 1, i72, iwbVar);
        lxb.l(ff8Var2, 3, nwb.I5, iwbVar);
        lxb.l(ff8Var2, 5, i72, iwbVar);
        ff8Var2.setOccupyStatusBar(false);
        ff8Var2.setAlpha(0.0f);
        if (this.z1) {
        }
        this.b.addView(ff8Var2, k1f.c(-2.0f, -1));
        ff8Var2.setActionBarMenuOnItemClick(new gf8(this));
        View view3 = new View(parentActivity2);
        this.l1 = view3;
        view3.setAlpha(0.0f);
        int i82 = nwb.V5;
        lxb.h(i82, iwbVar, view3);
        this.b.addView(view3, k1f.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.m1 = view22;
        lxb.h(i82, iwbVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, k1f.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.n1 = textView2;
        textView2.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(nwb.w0(nwb.Hi, this.H0));
        textView2.setTextSize(1, 14.0f);
        if (this.z1) {
        }
        textView2.setTypeface(bm.o());
        int M4 = bm.M(8.0f);
        int i92 = nwb.Di;
        int w03 = nwb.w0(i92, this.H0);
        int i102 = nwb.Fi;
        int w022 = nwb.w0(i102, this.H0);
        pg0 i02 = nwb.i0(M4, M4, M4, M4, w03, w022, w022);
        hxb M22 = lxb.M(i92);
        hxb M32 = lxb.M(i102);
        textView2.setBackground(i02);
        lxb.j(textView2, i02, M22, M32, iwbVar);
        df8Var2.addView(textView2, k1f.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new ix5(this, iwbVar, (byte) 23));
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
            mf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        e41.a((FrameLayout) this.b, new zz((byte) 11));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        e41.h((FrameLayout) this.b);
    }

    public final void y0() {
        TextView textView = this.n1;
        if (textView != null) {
            int w0 = nwb.w0(nwb.Hi, this.H0);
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
        ef8 ef8Var = this.i1;
        View childAt = ef8Var.getChildAt(0);
        int top = childAt.getTop() - ef8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        ff8 ff8Var = this.k1;
        Object tag = ff8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                ff8Var.setTag(num);
                animatorSet = this.s1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.s1 = null;
                }
                View view = this.l1;
                if (z) {
                    ff8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.s1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.s1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(ff8Var, (Property<ff8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.s1.addListener(new if8(this, (byte) 0));
                    this.s1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            ff8Var.setTag(num);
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
        ef8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - ef8Var.getScrollY() > ef8Var.getMeasuredHeight();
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
        this.t1.addListener(new if8(this, (byte) 1));
        this.t1.start();
    }
}

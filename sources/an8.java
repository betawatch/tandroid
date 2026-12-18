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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class an8 extends jz0 {
    public static final /* synthetic */ int H1 = 0;
    public final int A1;
    public final int B1;
    public final boolean C1;
    public h52 D1;
    public final ArrayList E1;
    public final ArrayList F1;
    public final TLRPC.TL_userContact_old2 G1;
    public final br4 k1;
    public final tm8 l1;
    public final LinearLayout m1;
    public final um8 n1;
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
    public an8(e eVar, dz2 dz2Var, TLRPC.User user, Uri uri, File file, String str, String str2, String str3, final f6c f6cVar) {
        super(1, f6cVar, (Context) eVar.getParentActivity(), false);
        ArrayList f2;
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
        String m = gz2.m(0, str4, str5);
        ArrayList arrayList5 = new ArrayList();
        if (uri != null) {
            f2 = cm.f2(uri, this.a, false, arrayList5, m);
        } else if (file != null) {
            f2 = cm.f2(Uri.fromFile(file), this.a, false, arrayList5, m);
            file.delete();
            this.C1 = true;
        } else {
            if (str != null) {
                bm bmVar = new bm();
                bmVar.c = 0;
                String concat = "TEL;MOBILE:+".concat(str);
                bmVar.b = concat;
                bmVar.a.add(concat);
                arrayList4.add(bmVar);
                this.C1 = true;
            } else {
                String str6 = dz2Var.b;
                if (str6 != null) {
                    f2 = cm.f2(Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, str6), this.a, true, arrayList5, m);
                } else {
                    bm bmVar2 = new bm();
                    bmVar2.c = 0;
                    String str7 = "TEL;MOBILE:+" + dz2Var.m.phone;
                    bmVar2.b = str7;
                    bmVar2.a.add(str7);
                    arrayList4.add(bmVar2);
                }
            }
            f2 = null;
        }
        TLRPC.User user2 = (user != null || dz2Var == null) ? user : dz2Var.m;
        if (f2 != null) {
            for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                bm bmVar3 = (bm) arrayList5.get(i3);
                if (bmVar3.c == 0) {
                    int i4 = 0;
                    while (true) {
                        int size = this.F1.size();
                        ArrayList arrayList6 = this.F1;
                        if (i4 >= size) {
                            arrayList6.add(bmVar3);
                            break;
                        } else {
                            if (((bm) arrayList6.get(i4)).c(false).equals(bmVar3.c(false))) {
                                bmVar3.d = false;
                                break;
                            }
                            i4++;
                        }
                    }
                } else {
                    this.E1.add(bmVar3);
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
                sm8 sm8Var = new sm8(this, parentActivity, parentActivity);
                sm8Var.setWillNotDraw(false);
                this.b = sm8Var;
                this.w0 = false;
                this.x0 = false;
                this.k1 = new br4((Object) this, (byte) 25);
                tm8 tm8Var = new tm8(this, parentActivity);
                this.l1 = tm8Var;
                tm8Var.setClipToPadding(false);
                tm8Var.setVerticalScrollBarEnabled(false);
                sm8Var.addView(tm8Var, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
                LinearLayout linearLayout = new LinearLayout(parentActivity);
                this.m1 = linearLayout;
                linearLayout.setOrientation(1);
                tm8Var.addView(linearLayout, zdf.x(-1, -1, 51));
                tm8Var.setOnScrollChangeListener(new qm8(this));
                i = this.x1;
                for (i2 = 0; i2 < i; i2++) {
                    ViewGroup z = this.k1.z(parentActivity, i2);
                    this.m1.addView(z, zdf.o(-1, -2));
                    if ((i2 >= this.y1 && i2 < this.z1) || (i2 >= this.A1 && i2 < this.B1)) {
                        z.setBackgroundDrawable(j6c.K0(false));
                        z.setOnClickListener(new ve((Object) this, i2, (Object) z, (byte) 12));
                        z.setOnLongClickListener(new View.OnLongClickListener() { // from class: rm8
                            @Override // android.view.View.OnLongClickListener
                            public final boolean onLongClick(View view) {
                                bm bmVar4;
                                an8 an8Var = an8.this;
                                int i7 = i2;
                                f6c f6cVar2 = f6cVar;
                                Activity activity = parentActivity;
                                int i8 = an8Var.y1;
                                if (i7 < i8 || i7 >= an8Var.z1) {
                                    int i9 = an8Var.A1;
                                    bmVar4 = (i7 < i9 || i7 >= an8Var.B1) ? null : (bm) an8Var.E1.get(i7 - i9);
                                } else {
                                    bmVar4 = (bm) an8Var.F1.get(i7 - i8);
                                }
                                if (bmVar4 == null) {
                                    return false;
                                }
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", bmVar4.c(false)));
                                if (d51.a(an8Var.r1)) {
                                    if (bmVar4.c == 3) {
                                        new d51((FrameLayout) an8Var.b, f6cVar2).k(false).j();
                                        return true;
                                    }
                                    o41 o41Var = new o41(activity, f6cVar2);
                                    int i10 = bmVar4.c;
                                    mi6 mi6Var = o41Var.b;
                                    if (i10 == 0) {
                                        mi6Var.setText(on6.M0(2131746901, null));
                                        o41Var.a.setImageResource(R.drawable.msg_calls);
                                    } else if (i10 == 1) {
                                        mi6Var.setText(on6.M0(2131751162, null));
                                        o41Var.a.setImageResource(R.drawable.msg_mention);
                                    } else {
                                        mi6Var.setText(on6.M0(2131743714, null));
                                        o41Var.a.setImageResource(R.drawable.msg_info);
                                    }
                                    if (cm.F3()) {
                                        w41.f((FrameLayout) an8Var.b, o41Var, 1500).j();
                                    }
                                }
                                return true;
                            }
                        });
                    }
                }
                um8 um8Var = new um8(this, parentActivity);
                this.n1 = um8Var;
                m7c.h(j6c.b5, f6cVar, um8Var);
                um8Var.setBackButtonImage(R.drawable.ic_ab_back);
                int i7 = j6c.d5;
                m7c.l(um8Var, 1, i7, f6cVar);
                m7c.l(um8Var, 3, j6c.C5, f6cVar);
                m7c.l(um8Var, 5, i7, f6cVar);
                um8Var.setOccupyStatusBar(false);
                um8Var.setAlpha(0.0f);
                if (this.C1) {
                    um8Var.setTitle(on6.M0(2131745058, null));
                } else {
                    um8Var.setTitle(on6.M0(2131754442, null));
                }
                this.b.addView(um8Var, zdf.c(-2.0f, -1));
                um8Var.setActionBarMenuOnItemClick(new vm8(this));
                View view = new View(parentActivity);
                this.o1 = view;
                view.setAlpha(0.0f);
                int i8 = j6c.P5;
                m7c.h(i8, f6cVar, view);
                this.b.addView(view, zdf.c(1.0f, -1));
                View view2 = new View(parentActivity);
                this.p1 = view2;
                m7c.h(i8, f6cVar, view2);
                view2.setAlpha(0.0f);
                this.b.addView(view2, zdf.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
                TextView textView = new TextView(parentActivity);
                this.q1 = textView;
                textView.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                textView.setGravity(17);
                textView.setTextColor(j6c.u0(j6c.Bi, this.K0));
                textView.setTextSize(1, 14.0f);
                if (this.C1) {
                    textView.setText(on6.M0(2131745058, null));
                } else {
                    textView.setText(on6.M0(2131754442, null));
                }
                textView.setTypeface(cm.o());
                int M = cm.M(8.0f);
                int i9 = j6c.xi;
                int u0 = j6c.u0(i9, this.K0);
                int i10 = j6c.zi;
                int u02 = j6c.u0(i10, this.K0);
                w2a g0 = j6c.g0(M, M, M, M, u0, u02, u02);
                i7c M2 = m7c.M(i9);
                i7c M3 = m7c.M(i10);
                textView.setBackground(g0);
                m7c.j(textView, g0, M2, M3, f6cVar);
                sm8Var.addView(textView, zdf.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
                textView.setOnClickListener(new k36(this, f6cVar, (byte) 23));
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
        sm8 sm8Var2 = new sm8(this, parentActivity2, parentActivity2);
        sm8Var2.setWillNotDraw(false);
        this.b = sm8Var2;
        this.w0 = false;
        this.x0 = false;
        this.k1 = new br4((Object) this, (byte) 25);
        tm8 tm8Var2 = new tm8(this, parentActivity2);
        this.l1 = tm8Var2;
        tm8Var2.setClipToPadding(false);
        tm8Var2.setVerticalScrollBarEnabled(false);
        sm8Var2.addView(tm8Var2, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 77.0f));
        LinearLayout linearLayout2 = new LinearLayout(parentActivity2);
        this.m1 = linearLayout2;
        linearLayout2.setOrientation(1);
        tm8Var2.addView(linearLayout2, zdf.x(-1, -1, 51));
        tm8Var2.setOnScrollChangeListener(new qm8(this));
        i = this.x1;
        while (i2 < i) {
        }
        um8 um8Var2 = new um8(this, parentActivity2);
        this.n1 = um8Var2;
        m7c.h(j6c.b5, f6cVar, um8Var2);
        um8Var2.setBackButtonImage(R.drawable.ic_ab_back);
        int i72 = j6c.d5;
        m7c.l(um8Var2, 1, i72, f6cVar);
        m7c.l(um8Var2, 3, j6c.C5, f6cVar);
        m7c.l(um8Var2, 5, i72, f6cVar);
        um8Var2.setOccupyStatusBar(false);
        um8Var2.setAlpha(0.0f);
        if (this.C1) {
        }
        this.b.addView(um8Var2, zdf.c(-2.0f, -1));
        um8Var2.setActionBarMenuOnItemClick(new vm8(this));
        View view3 = new View(parentActivity2);
        this.o1 = view3;
        view3.setAlpha(0.0f);
        int i82 = j6c.P5;
        m7c.h(i82, f6cVar, view3);
        this.b.addView(view3, zdf.c(1.0f, -1));
        View view22 = new View(parentActivity2);
        this.p1 = view22;
        m7c.h(i82, f6cVar, view22);
        view22.setAlpha(0.0f);
        this.b.addView(view22, zdf.d(-1, 1.0f, 83, 0.0f, 0.0f, 0.0f, 77.0f));
        TextView textView2 = new TextView(parentActivity2);
        this.q1 = textView2;
        textView2.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        textView2.setGravity(17);
        textView2.setTextColor(j6c.u0(j6c.Bi, this.K0));
        textView2.setTextSize(1, 14.0f);
        if (this.C1) {
        }
        textView2.setTypeface(cm.o());
        int M4 = cm.M(8.0f);
        int i92 = j6c.xi;
        int u03 = j6c.u0(i92, this.K0);
        int i102 = j6c.zi;
        int u022 = j6c.u0(i102, this.K0);
        w2a g02 = j6c.g0(M4, M4, M4, M4, u03, u022, u022);
        i7c M22 = m7c.M(i92);
        i7c M32 = m7c.M(i102);
        textView2.setBackground(g02);
        m7c.j(textView2, g02, M22, M32, f6cVar);
        sm8Var2.addView(textView2, zdf.d(-1, 48.0f, 83, 14.0f, 14.0f, 14.0f, 14.0f));
        textView2.setOnClickListener(new k36(this, f6cVar, (byte) 23));
    }

    @Override // jz0
    public final void k0() {
        super.k0();
        try {
            x0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // jz0, android.app.Dialog
    public final void onStart() {
        super.onStart();
        w41.a((FrameLayout) this.b, new f00((byte) 11));
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        w41.h((FrameLayout) this.b);
    }

    public final void x0() {
        TextView textView = this.q1;
        if (textView != null) {
            int u0 = j6c.u0(j6c.Bi, this.K0);
            if (!textView.isEnabled()) {
                u0 &= ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            if (textView.getCurrentTextColor() != u0) {
                textView.setTextColor(u0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(boolean z) {
        Integer num;
        AnimatorSet animatorSet;
        Integer num2 = 1;
        tm8 tm8Var = this.l1;
        View childAt = tm8Var.getChildAt(0);
        int top = childAt.getTop() - tm8Var.getScrollY();
        if (top < 0) {
            top = 0;
        }
        boolean z2 = top <= 0;
        um8 um8Var = this.n1;
        Object tag = um8Var.getTag();
        if (z2) {
            if (tag == null) {
                num = num2;
                um8Var.setTag(num);
                animatorSet = this.v1;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.v1 = null;
                }
                View view = this.o1;
                if (z) {
                    um8Var.setAlpha(z2 ? 1.0f : 0.0f);
                    view.setAlpha(z2 ? 1.0f : 0.0f);
                } else {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.v1 = animatorSet2;
                    animatorSet2.setDuration(180L);
                    AnimatorSet animatorSet3 = this.v1;
                    Property property = View.ALPHA;
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(um8Var, (Property<um8, Float>) property, z2 ? 1.0f : 0.0f), ObjectAnimator.ofFloat(view, (Property<View, Float>) property, z2 ? 1.0f : 0.0f));
                    this.v1.addListener(new xm8(this, (byte) 0));
                    this.v1.start();
                }
            }
        } else if (tag != null) {
            num = null;
            um8Var.setTag(num);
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
        tm8Var.getMeasuredHeight();
        boolean z3 = childAt.getBottom() - tm8Var.getScrollY() > tm8Var.getMeasuredHeight();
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
        this.w1.addListener(new xm8(this, (byte) 1));
        this.w1.start();
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }
}

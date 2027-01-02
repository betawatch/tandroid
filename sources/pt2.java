// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pt2 extends e implements fq7, ip5 {
    public wre H;
    public nt2 I;
    public wre J;
    public ad7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public ot2 S;
    public final jp5 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public vf0 Y;
    public FrameLayout Z;
    public vja a;
    public ogf a0;
    public qu3 b;
    public boolean b0;
    public qu3 c;
    public boolean c0;
    public qu3 d;
    public n57 d0;
    public vf0 e;
    public TextView f;
    public TextView h;
    public md0 n;
    public final ave r;
    public RadialProgressView s;
    public c91 w;
    public AnimatorSet x;
    public wre y;

    public pt2(Bundle bundle, ave aveVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = aveVar;
        this.T = new jp5(0, true, true);
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // ip5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ip5
    public final void N(final qzb qzbVar, final qzb qzbVar2, final double d, String str, final qnc qncVar, final qnc qncVar2, final boolean z, final hbd hbdVar) {
        pm.h3(new Runnable() { // from class: ft2
            @Override // java.lang.Runnable
            public final void run() {
                pt2.this.l0(qncVar2, qzbVar, qzbVar2, qncVar, hbdVar, d, z);
            }
        });
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.W = this.V;
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.O7));
        hashSet.add(Integer.valueOf(eve.N7));
        hashSet.add(Integer.valueOf(eve.M7));
        hashSet.add(Integer.valueOf(eve.L7));
        hashSet.add(Integer.valueOf(eve.K7));
        hashSet.add(Integer.valueOf(eve.J7));
        hashSet.add(Integer.valueOf(eve.I7));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.f6));
        hashSet.add(Integer.valueOf(eve.e6));
        hashSet.add(Integer.valueOf(eve.B6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
    }

    @Override // ip5
    public final void b0() {
        pm.h3(new et2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.M;
        sja sjaVar = this.simpleActionBar;
        if (z) {
            sjaVar.setTitle(md6.M0(2131747884, null));
        } else {
            sjaVar.setTitle(md6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, md6.M0(this.M ? 2131751676 : 2131745475, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i = eve.X5;
        ave aveVar = this.r;
        fwe.h(i, aveVar, frameLayout2);
        vf0 vf0Var = new vf0(context);
        this.e = vf0Var;
        vf0Var.setRoundRadius(pm.M(32.0f));
        byte b2 = 5;
        this.Z.addView(this.e, f2i.d(64, 64.0f, (md6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        c91 c91Var = new c91(this, context, paint, b2);
        this.w = c91Var;
        this.Z.addView(c91Var, f2i.d(64, 64.0f, (md6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pm.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b3 = 0;
        this.s.setNoProgress(false);
        this.Z.addView(this.s, f2i.d(64, 64.0f, (md6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        p0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        fwe.X(textView, eve.A6, aveVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(md6.a0 ? 5 : 3);
        this.f.setTypeface(pm.o());
        FrameLayout frameLayout3 = this.Z;
        TextView textView3 = this.f;
        boolean z2 = md6.a0;
        TextView m = qm8.m(frameLayout3, textView3, f2i.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = m;
        fwe.X(m, eve.u6, aveVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(md6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.Z;
        TextView textView4 = this.h;
        boolean z3 = md6.a0;
        frameLayout4.addView(textView4, f2i.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        qu3 qu3Var = new qu3(context, md6.M0(2131750612, null), false, false, -1, this.r);
        this.b = qu3Var;
        qu3Var.d.setImeOptions(5);
        fwe.h(i, aveVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jt2
            public final /* synthetic */ pt2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b4 = b3;
                pt2 pt2Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 == 5) {
                            pt2Var.c.d.requestFocus();
                            pu3 pu3Var = pt2Var.c.d;
                            pu3Var.setSelection(pu3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            pt2Var.a.performClick();
                        } else if (i2 == 5) {
                            pt2Var.d.d.requestFocus();
                            pt2Var.d.d.setSelection(pt2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            pt2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new mt2());
        this.b.setText(this.Q);
        qu3 qu3Var2 = new qu3(context, md6.M0(2131748668, null), false, false, -1, this.r);
        this.c = qu3Var2;
        qu3Var2.d.setImeOptions(5);
        fwe.h(i, aveVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jt2
            public final /* synthetic */ pt2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b4 = b;
                pt2 pt2Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 == 5) {
                            pt2Var.c.d.requestFocus();
                            pu3 pu3Var = pt2Var.c.d;
                            pu3Var.setSelection(pu3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            pt2Var.a.performClick();
                        } else if (i2 == 5) {
                            pt2Var.d.d.requestFocus();
                            pt2Var.d.d.setSelection(pt2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            pt2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.R);
        qu3 qu3Var3 = new qu3(context, md6.M0(2131754388, null), true, true, getMessagesController().r4.L.f(), this.r);
        this.d = qu3Var3;
        fwe.G(qu3Var3.d, eve.Rc, aveVar);
        this.d.d.setImeOptions(6);
        fwe.h(i, aveVar, this.d);
        final byte b4 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jt2
            public final /* synthetic */ pt2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b42 = b4;
                pt2 pt2Var = this.b;
                switch (b42) {
                    case 0:
                        if (i2 == 5) {
                            pt2Var.c.d.requestFocus();
                            pu3 pu3Var = pt2Var.c.d;
                            pu3Var.setSelection(pu3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            pt2Var.a.performClick();
                        } else if (i2 == 5) {
                            pt2Var.d.d.requestFocus();
                            pt2Var.d.d.setSelection(pt2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            pt2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.M) {
            final w8d b22 = getMessagesController().b2(Long.valueOf(this.L));
            wre wreVar = new wre(context, aveVar);
            this.y = wreVar;
            wreVar.o(R.drawable.msg_addphoto, md6.a0(null, null, 2131743749, b22.first_name), true);
            this.y.setBackground(eve.K0(aveVar, true));
            wre wreVar2 = this.y;
            int i2 = eve.p6;
            int i3 = eve.o6;
            wreVar2.g(i2, i3);
            final n39 n39Var = new n39(R.raw.photo_suggest_icon, pm.M(50.0f), pm.M(50.0f), false, null);
            this.y.e.setTranslationX(-pm.M(8.0f));
            this.y.e.setAnimation(n39Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: lt2
                public final /* synthetic */ pt2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b3;
                    final n39 n39Var2 = n39Var;
                    w8d w8dVar = b22;
                    final pt2 pt2Var = this.b;
                    final byte b6 = 1;
                    final byte b7 = 0;
                    switch (b5) {
                        case 0:
                            pt2Var.V = (byte) 1;
                            jp5 jp5Var = pt2Var.T;
                            jp5Var.P = w8dVar;
                            u9d u9dVar = w8dVar.photo;
                            jp5Var.n((u9dVar != null ? u9dVar.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: ht2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b6;
                                    n39 n39Var3 = n39Var2;
                                    pt2 pt2Var2 = pt2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(86);
                                                pt2Var2.H.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(85);
                                                pt2Var2.y.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            n39Var2.I(0);
                            n39Var2.L(43);
                            pt2Var.y.e.d();
                            break;
                        default:
                            pt2Var.V = (byte) 2;
                            jp5 jp5Var2 = pt2Var.T;
                            jp5Var2.P = w8dVar;
                            u9d u9dVar2 = w8dVar.photo;
                            jp5Var2.n((u9dVar2 != null ? u9dVar2.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: ht2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b7;
                                    n39 n39Var3 = n39Var2;
                                    pt2 pt2Var2 = pt2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(86);
                                                pt2Var2.H.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(85);
                                                pt2Var2.y.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            n39Var2.I(0);
                            n39Var2.L(43);
                            pt2Var.H.e.d();
                            break;
                    }
                }
            });
            wre wreVar3 = new wre(context, aveVar);
            this.H = wreVar3;
            wreVar3.o(R.drawable.msg_addphoto, md6.a0(null, null, 2131743030, b22.first_name), false);
            this.H.setBackground(eve.K0(aveVar, true));
            this.H.g(i2, i3);
            final n39 n39Var2 = new n39(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
            this.H.e.setTranslationX(-pm.M(8.0f));
            this.H.e.setAnimation(n39Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: lt2
                public final /* synthetic */ pt2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b;
                    final n39 n39Var22 = n39Var2;
                    w8d w8dVar = b22;
                    final pt2 pt2Var = this.b;
                    final byte b6 = 1;
                    final byte b7 = 0;
                    switch (b5) {
                        case 0:
                            pt2Var.V = (byte) 1;
                            jp5 jp5Var = pt2Var.T;
                            jp5Var.P = w8dVar;
                            u9d u9dVar = w8dVar.photo;
                            jp5Var.n((u9dVar != null ? u9dVar.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: ht2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b6;
                                    n39 n39Var3 = n39Var22;
                                    pt2 pt2Var2 = pt2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(86);
                                                pt2Var2.H.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(85);
                                                pt2Var2.y.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            n39Var22.I(0);
                            n39Var22.L(43);
                            pt2Var.y.e.d();
                            break;
                        default:
                            pt2Var.V = (byte) 2;
                            jp5 jp5Var2 = pt2Var.T;
                            jp5Var2.P = w8dVar;
                            u9d u9dVar2 = w8dVar.photo;
                            jp5Var2.n((u9dVar2 != null ? u9dVar2.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: ht2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b7;
                                    n39 n39Var3 = n39Var22;
                                    pt2 pt2Var2 = pt2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(86);
                                                pt2Var2.H.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!pt2Var2.T.g()) {
                                                n39Var3.L(85);
                                                pt2Var2.y.e.d();
                                                break;
                                            } else {
                                                n39Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            n39Var22.I(0);
                            n39Var22.L(43);
                            pt2Var.H.e.d();
                            break;
                    }
                }
            });
            this.Y = new vf0(context);
            this.I = new nt2(this, context, aveVar);
            md0 md0Var = this.n;
            if (md0Var == null) {
                md0Var = new md0(0, b22);
                this.n = md0Var;
            }
            this.Y.h(b22.photo, md0Var);
            this.I.addView(this.Y, f2i.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(md6.M0(2131745616, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(eve.K0(aveVar, true));
            this.I.g(i2, i3);
            this.I.setOnClickListener(new b0(this, context, b22, (byte) 26));
            wre wreVar4 = new wre(context, aveVar);
            this.J = wreVar4;
            wreVar4.o(R.drawable.menu_birthday, md6.a0(null, null, 2131743029, new Object[0]), false);
            this.J.setBackground(eve.K0(aveVar, true));
            this.J.g(i2, i3);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(pm.M(4.0f));
            this.J.setOnClickListener(new mc1((Object) this, (Object) b22, (byte) 23));
            x8d c2 = getMessagesController().c2(this.L);
            if (c2 != null) {
                TLRPC.Photo photo = c2.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = c2.fallback_photo;
                }
            }
            s0();
        }
        ogf ogfVar = new ogf(this, new i82(this, (byte) 10), new ql2(this, b4), null);
        this.a0 = ogfVar;
        ogfVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new tj1(this, frameLayout, b4));
        frameLayout.addView(this.a0, f2i.e(-1, -1, jq7.D1));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ad7 ad7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = rd7.A5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            r0();
            return;
        }
        if (i == jq7.k3 && (ad7Var = (ad7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(ad7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.X = (TLRPC.Photo) arrayList.get(0);
                s0();
            }
        }
    }

    @Override // ip5
    public final boolean g() {
        return this.W != 1;
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final String h0() {
        w8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        return (b2 == null || TextUtils.isEmpty(b2.phone)) ? this.P : b2.phone;
    }

    public final void i0(wfb wfbVar) {
        xne xneVar = new xne();
        xneVar.id = getMessagesController().s1(this.L);
        xneVar.birthday = wfbVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(xneVar, new jg(this, (byte) 15));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(w8d w8dVar) {
        this.U = null;
        n0(null, null, null, null, null, 0.0d, 2);
        w8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        b2.photo.personal = false;
        x8d c2 = rd7.w1(this.currentAccount).c2(this.L);
        if (c2 != null) {
            c2.personal_photo = null;
            c2.flags &= -2097153;
            getMessagesStorage().r2(c2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            b2.photo.photo_id = photo.id;
            ArrayList<qnc> arrayList = photo.sizes;
            qnc y = sc4.y(arrayList, 100, false, null, false);
            qnc y2 = sc4.y(arrayList, 1000, false, null, false);
            if (y != null) {
                b2.photo.photo_small = y.location;
            }
            if (y2 != null) {
                b2.photo.photo_big = y2.location;
            }
        } else {
            b2.photo = null;
            b2.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(w8dVar);
        getMessagesStorage().s1(arrayList2, null, false, true);
        s0();
        getNotificationCenter().k(jq7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void k0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.j1()));
            jq7.f(this.currentAccount).k(jq7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void l0(qnc qncVar, qzb qzbVar, qzb qzbVar2, qnc qncVar2, hbd hbdVar, double d, boolean z) {
        jp5 jp5Var = this.T;
        if (jp5Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = qncVar.location;
        } else if (b == 1 && getParentLayout() != null) {
            hm5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof ku1) {
                    ku1 ku1Var = (ku1) eVar;
                    e eVar2 = lastFragment;
                    if (ku1Var.a() == this.L && ku1Var.k4 == 0) {
                        ku1Var.Db(false, null);
                        int size2 = arrayList.size() - 1;
                        while (size2 >= 0) {
                            e eVar3 = eVar2;
                            if (arrayList.get(size2) != eVar3) {
                                ((e) arrayList.get(size2)).removeSelfFromStack();
                            }
                            size2--;
                            eVar2 = eVar3;
                        }
                        eVar2.finishFragment();
                    } else {
                        lastFragment = eVar2;
                    }
                }
                arrayList.add((e) fragmentStack.get(size));
                size--;
            }
        }
        if (qzbVar == null && qzbVar2 == null) {
            this.e.m(vo5.e(this.U), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
            if (this.W == 2) {
                p0(true, false);
            } else {
                ogc ogcVar = new ogc();
                u6a.B(this.currentAccount);
                ogcVar.random_id = u6a.D();
                ogcVar.dialog_id = this.L;
                ogcVar.unread = true;
                ogcVar.out = true;
                int i = getUserConfig().i();
                ogcVar.id = i;
                ogcVar.local_id = i;
                umc umcVar = new umc();
                ogcVar.from_id = umcVar;
                umcVar.user_id = getUserConfig().e();
                ogcVar.flags |= 256;
                umc umcVar2 = new umc();
                ogcVar.peer_id = umcVar2;
                umcVar2.user_id = this.L;
                ogcVar.date = getConnectionsManager().getCurrentTime();
                kcc kccVar = new kcc();
                ogcVar.action = kccVar;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                kccVar.photo = tL_photo;
                tL_photo.sizes.add(qncVar);
                kccVar.photo.sizes.add(qncVar2);
                kccVar.video = z;
                kccVar.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                n57 n57Var = new n57(this.currentAccount, ogcVar, false, false);
                this.d0 = n57Var;
                arrayList2.add(n57Var);
                new ArrayList().add(ogcVar);
                rd7.w1(this.currentAccount).E5(0, this.L, arrayList2);
                getMessagesController().t4.put(ogcVar.local_id, jp5Var);
            }
        } else {
            w8d b2 = getMessagesController().b2(Long.valueOf(this.L));
            if (this.d0 == null && b2 != null) {
                boolean z2 = qzbVar2 != null;
                b2.flags |= 32;
                v9d v9dVar = new v9d();
                b2.photo = v9dVar;
                v9dVar.personal = true;
                v9dVar.photo_id = 0L;
                v9dVar.has_video = z2;
                if (qncVar != null) {
                    v9dVar.photo_small = qncVar.location;
                }
                if (qncVar2 != null) {
                    v9dVar.photo_big = qncVar2.location;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(b2);
                getMessagesStorage().s1(arrayList3, null, false, true);
                getNotificationCenter().k(jq7.e0, new Object[0]);
                jq7 notificationCenter = getNotificationCenter();
                int i2 = rd7.A5;
                notificationCenter.k(2, 2);
            }
            n0(this.U, qncVar2.location, qzbVar, qzbVar2, hbdVar, d, this.W);
            p0(false, true);
        }
        s0();
    }

    public final void m0(TLRPC.FileLocation fileLocation, qzb qzbVar, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation == null && qzbVar == null) || tLObject == null) {
                return;
            }
            psd psdVar = (psd) tLObject;
            ArrayList<qnc> arrayList = psdVar.photo.sizes;
            w8d b2 = getMessagesController().b2(Long.valueOf(this.L));
            x8d c2 = rd7.w1(this.currentAccount).c2(this.L);
            if (c2 != null) {
                c2.personal_photo = psdVar.photo;
                c2.flags |= TLObject.FLAG_21;
                getMessagesStorage().r2(c2, true);
            }
            if (b2 != null) {
                qnc y = sc4.y(arrayList, 100, false, null, false);
                qnc y2 = sc4.y(arrayList, 1000, false, null, false);
                if (y != null && fileLocation != null) {
                    sc4.I(this.currentAccount);
                    File M = sc4.M(y, null, true, true);
                    sc4.I(this.currentAccount);
                    sc4.M(fileLocation, null, true, true).renameTo(M);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String k = dja.k(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(y.location.volume_id);
                    sb2.append("_");
                    uo5.z().P(k, dja.k(sb2, y.location.local_id, "@50_50"), vo5.l(this.currentAccount, 1, b2));
                }
                if (y2 != null && fileLocation2 != null) {
                    sc4.I(this.currentAccount);
                    File M2 = sc4.M(y2, null, true, true);
                    sc4.I(this.currentAccount);
                    sc4.M(fileLocation2, null, true, true).renameTo(M2);
                }
                gc8.a(psdVar.photo, b2, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(b2);
                getMessagesStorage().s1(arrayList2, null, false, true);
                getMessagesController().W0(this.L);
                getNotificationCenter().k(jq7.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        d41.b0(this).V(arrayList2, pm.X2(md6.a0("UserCustomPhotoSeted", null, 2131743094, b2.first_name)), null, null).j();
                    } else {
                        d41.b0(this).V(arrayList2, pm.X2(md6.a0("UserCustomPhotoSeted", null, 2131743094, b2.first_name)), null, null).j();
                    }
                }
            }
            this.U = null;
            s0();
        }
    }

    public final void n0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, qzb qzbVar, final qzb qzbVar2, hbd hbdVar, double d, final int i) {
        jle jleVar = new jle();
        jleVar.user_id = getMessagesController().s1(this.L);
        if (qzbVar != null) {
            jleVar.file = qzbVar;
        }
        if (qzbVar2 != null) {
            jleVar.video = qzbVar2;
            jleVar.video_start_ts = d;
            jleVar.flags |= 4;
        }
        if (hbdVar != null) {
            jleVar.video_emoji_markup = hbdVar;
        }
        if (i == 1) {
            jleVar.suggest = true;
        } else {
            jleVar.save = true;
        }
        getConnectionsManager().sendRequest(jleVar, new RequestDelegate() { // from class: it2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                pm.h3(new kt2(pt2.this, fileLocation, qzbVar2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, jq7.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        this.O = rd7.w1(this.currentAccount).c4.getBoolean("dialog_bar_exception" + this.L, false);
        w8d b2 = this.L != 0 ? getMessagesController().b2(Long.valueOf(this.L)) : null;
        jp5 jp5Var = this.T;
        if (jp5Var != null) {
            jp5Var.a = this;
            jp5Var.b = this;
        }
        this.K = rd7.w1(this.currentAccount).W0(this.L);
        return b2 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, jq7.k3);
        jp5 jp5Var = this.T;
        if (jp5Var != null) {
            jp5Var.c();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.T.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        r0();
        this.T.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        w8d b2;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
                return;
            }
            this.n.p(b2);
            this.e.invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void p0(boolean z, boolean z2) {
        if (this.s == null) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.s;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.s.setVisibility(0);
                this.w.setAlpha(1.0f);
                this.w.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.s.setVisibility(4);
            this.w.setAlpha(0.0f);
            this.w.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        RadialProgressView radialProgressView2 = this.s;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.w.setVisibility(0);
            AnimatorSet animatorSet3 = this.x;
            RadialProgressView radialProgressView3 = this.s;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<c91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<c91, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new a8((Object) this, z, (byte) 23));
        this.x.start();
    }

    public final void r0() {
        w8d b2;
        if (this.f == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(h0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(md6.M0(2131748011, null));
        } else {
            textView.setText(x98.g().f("+" + h0()));
        }
        this.h.setText(md6.d0(this.currentAccount, b2, null, null));
        if (this.U == null) {
            vf0 vf0Var = this.e;
            md0 md0Var = new md0(0, b2);
            this.n = md0Var;
            vf0Var.h(b2, md0Var);
        }
    }

    public final void s0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        u9d u9dVar = b2.photo;
        if (u9dVar != null && u9dVar.personal && (photo = this.X) != null) {
            this.Y.m(vo5.h(sc4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        md0 md0Var = this.n;
        if (md0Var == null) {
            md0Var = new md0(0, b2);
            this.n = md0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        vf0 vf0Var = this.e;
        if (fileLocation == null) {
            vf0Var.h(b2, md0Var);
        } else {
            vf0Var.m(vo5.e(fileLocation), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public pt2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new jp5(0, true, true);
    }
}

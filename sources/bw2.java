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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bw2 extends e implements uv7, nu5 {
    public tfe H;
    public zv2 I;
    public tfe J;
    public qi7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public aw2 S;
    public final ou5 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public cg0 Y;
    public FrameLayout Z;
    public pta a;
    public t4f a0;
    public px3 b;
    public boolean b0;
    public px3 c;
    public boolean c0;
    public px3 d;
    public xa7 d0;
    public cg0 e;
    public TextView f;
    public TextView h;
    public sd0 n;
    public final wie r;
    public RadialProgressView s;
    public t91 w;
    public AnimatorSet x;
    public tfe y;

    public bw2(Bundle bundle, wie wieVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = wieVar;
        this.T = new ou5(0, true, true);
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    @Override // nu5
    public final void N(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // nu5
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
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.f6));
        hashSet.add(Integer.valueOf(aje.e6));
        hashSet.add(Integer.valueOf(aje.B6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
    }

    @Override // nu5
    public final void c0() {
        nm.h3(new pv2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.M;
        mta mtaVar = this.simpleActionBar;
        if (z) {
            mtaVar.setTitle(ki6.M0(2131747917, null));
        } else {
            mtaVar.setTitle(ki6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv2(this));
        this.a = this.simpleActionBar.D(1, ki6.M0(this.M ? 2131751676 : 2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i = aje.X5;
        wie wieVar = this.r;
        cke.h(i, wieVar, frameLayout2);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(32.0f));
        byte b2 = 5;
        this.Z.addView(this.e, nqh.d(64, 64.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        t91 t91Var = new t91(this, context, paint, b2);
        this.w = t91Var;
        this.Z.addView(t91Var, nqh.d(64, 64.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(nm.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b3 = 0;
        this.s.setNoProgress(false);
        this.Z.addView(this.s, nqh.d(64, 64.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        q0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        cke.X(textView, aje.A6, wieVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(ki6.a0 ? 5 : 3);
        this.f.setTypeface(nm.o());
        FrameLayout frameLayout3 = this.Z;
        TextView textView3 = this.f;
        boolean z2 = ki6.a0;
        TextView m = vs8.m(frameLayout3, textView3, nqh.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = m;
        cke.X(m, aje.u6, wieVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(ki6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.Z;
        TextView textView4 = this.h;
        boolean z3 = ki6.a0;
        frameLayout4.addView(textView4, nqh.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        px3 px3Var = new px3(context, ki6.M0(2131750612, null), false, false, -1, this.r);
        this.b = px3Var;
        px3Var.d.setImeOptions(5);
        cke.h(i, wieVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: uv2
            public final /* synthetic */ bw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b4 = b3;
                bw2 bw2Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 == 5) {
                            bw2Var.c.d.requestFocus();
                            ox3 ox3Var = bw2Var.c.d;
                            ox3Var.setSelection(ox3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            bw2Var.a.performClick();
                        } else if (i2 == 5) {
                            bw2Var.d.d.requestFocus();
                            bw2Var.d.d.setSelection(bw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            bw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new yv2());
        this.b.setText(this.Q);
        px3 px3Var2 = new px3(context, ki6.M0(2131748671, null), false, false, -1, this.r);
        this.c = px3Var2;
        px3Var2.d.setImeOptions(5);
        cke.h(i, wieVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: uv2
            public final /* synthetic */ bw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b4 = b;
                bw2 bw2Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 == 5) {
                            bw2Var.c.d.requestFocus();
                            ox3 ox3Var = bw2Var.c.d;
                            ox3Var.setSelection(ox3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            bw2Var.a.performClick();
                        } else if (i2 == 5) {
                            bw2Var.d.d.requestFocus();
                            bw2Var.d.d.setSelection(bw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            bw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.R);
        px3 px3Var3 = new px3(context, ki6.M0(2131754388, null), true, true, getMessagesController().r4.K.f(), this.r);
        this.d = px3Var3;
        cke.G(px3Var3.d, aje.Rc, wieVar);
        this.d.d.setImeOptions(6);
        cke.h(i, wieVar, this.d);
        final byte b4 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: uv2
            public final /* synthetic */ bw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b42 = b4;
                bw2 bw2Var = this.b;
                switch (b42) {
                    case 0:
                        if (i2 == 5) {
                            bw2Var.c.d.requestFocus();
                            ox3 ox3Var = bw2Var.c.d;
                            ox3Var.setSelection(ox3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            bw2Var.a.performClick();
                        } else if (i2 == 5) {
                            bw2Var.d.d.requestFocus();
                            bw2Var.d.d.setSelection(bw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            bw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.M) {
            final qzc b22 = getMessagesController().b2(Long.valueOf(this.L));
            tfe tfeVar = new tfe(context, wieVar);
            this.y = tfeVar;
            tfeVar.o(R.drawable.msg_addphoto, ki6.a0(null, null, 2131743847, b22.first_name), true);
            this.y.setBackground(aje.K0(wieVar, true));
            tfe tfeVar2 = this.y;
            int i2 = aje.p6;
            int i3 = aje.o6;
            tfeVar2.g(i2, i3);
            final pa9 pa9Var = new pa9(R.raw.photo_suggest_icon, nm.M(50.0f), nm.M(50.0f), false, null);
            this.y.e.setTranslationX(-nm.M(8.0f));
            this.y.e.setAnimation(pa9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: wv2
                public final /* synthetic */ bw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b3;
                    final pa9 pa9Var2 = pa9Var;
                    qzc qzcVar = b22;
                    final bw2 bw2Var = this.b;
                    final byte b6 = 1;
                    final byte b7 = 0;
                    switch (b5) {
                        case 0:
                            bw2Var.V = (byte) 1;
                            ou5 ou5Var = bw2Var.T;
                            ou5Var.P = qzcVar;
                            TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                            ou5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new sd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b6;
                                    pa9 pa9Var3 = pa9Var2;
                                    bw2 bw2Var2 = bw2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(86);
                                                bw2Var2.H.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(85);
                                                bw2Var2.y.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            pa9Var2.I(0);
                            pa9Var2.L(43);
                            bw2Var.y.e.d();
                            break;
                        default:
                            bw2Var.V = (byte) 2;
                            ou5 ou5Var2 = bw2Var.T;
                            ou5Var2.P = qzcVar;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = qzcVar.photo;
                            ou5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new sd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b7;
                                    pa9 pa9Var3 = pa9Var2;
                                    bw2 bw2Var2 = bw2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(86);
                                                bw2Var2.H.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(85);
                                                bw2Var2.y.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            pa9Var2.I(0);
                            pa9Var2.L(43);
                            bw2Var.H.e.d();
                            break;
                    }
                }
            });
            tfe tfeVar3 = new tfe(context, wieVar);
            this.H = tfeVar3;
            tfeVar3.o(R.drawable.msg_addphoto, ki6.a0(null, null, 2131743128, b22.first_name), false);
            this.H.setBackground(aje.K0(wieVar, true));
            this.H.g(i2, i3);
            final pa9 pa9Var2 = new pa9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
            this.H.e.setTranslationX(-nm.M(8.0f));
            this.H.e.setAnimation(pa9Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: wv2
                public final /* synthetic */ bw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b;
                    final pa9 pa9Var22 = pa9Var2;
                    qzc qzcVar = b22;
                    final bw2 bw2Var = this.b;
                    final byte b6 = 1;
                    final byte b7 = 0;
                    switch (b5) {
                        case 0:
                            bw2Var.V = (byte) 1;
                            ou5 ou5Var = bw2Var.T;
                            ou5Var.P = qzcVar;
                            TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                            ou5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new sd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b6;
                                    pa9 pa9Var3 = pa9Var22;
                                    bw2 bw2Var2 = bw2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(86);
                                                bw2Var2.H.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(85);
                                                bw2Var2.y.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            pa9Var22.I(0);
                            pa9Var22.L(43);
                            bw2Var.y.e.d();
                            break;
                        default:
                            bw2Var.V = (byte) 2;
                            ou5 ou5Var2 = bw2Var.T;
                            ou5Var2.P = qzcVar;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = qzcVar.photo;
                            ou5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new sd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b7;
                                    pa9 pa9Var3 = pa9Var22;
                                    bw2 bw2Var2 = bw2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(86);
                                                bw2Var2.H.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bw2Var2.T.g()) {
                                                pa9Var3.L(85);
                                                bw2Var2.y.e.d();
                                                break;
                                            } else {
                                                pa9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            pa9Var22.I(0);
                            pa9Var22.L(43);
                            bw2Var.H.e.d();
                            break;
                    }
                }
            });
            this.Y = new cg0(context);
            this.I = new zv2(this, context, wieVar);
            sd0 sd0Var = this.n;
            if (sd0Var == null) {
                sd0Var = new sd0(0, b22);
                this.n = sd0Var;
            }
            this.Y.g(b22.photo, sd0Var);
            this.I.addView(this.Y, nqh.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(ki6.M0(2131745649, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(aje.K0(wieVar, true));
            this.I.g(i2, i3);
            this.I.setOnClickListener(new b0(this, context, b22, (byte) 26));
            tfe tfeVar4 = new tfe(context, wieVar);
            this.J = tfeVar4;
            tfeVar4.o(R.drawable.menu_birthday, ki6.a0(null, null, 2131743127, new Object[0]), false);
            this.J.setBackground(aje.K0(wieVar, true));
            this.J.g(i2, i3);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(nm.M(4.0f));
            this.J.setOnClickListener(new gd1((Object) this, (Object) b22, (byte) 24));
            rzc c2 = getMessagesController().c2(this.L);
            if (c2 != null) {
                TLRPC.Photo photo = c2.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = c2.fallback_photo;
                }
            }
            s0();
        }
        t4f t4fVar = new t4f(this, new fa2(this, (byte) 10), new zn2(this, b4), null);
        this.a0 = t4fVar;
        t4fVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new rk1(this, frameLayout, b4));
        frameLayout.addView(this.a0, nqh.e(-1, -1, yv7.D1));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // nu5
    public final boolean d() {
        return this.W != 1;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qi7 qi7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gj7.A5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            r0();
            return;
        }
        if (i == yv7.k3 && (qi7Var = (qi7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(qi7Var.b);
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

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final String j0() {
        qzc b2 = getMessagesController().b2(Long.valueOf(this.L));
        return (b2 == null || TextUtils.isEmpty(b2.phone)) ? this.P : b2.phone;
    }

    public final void k0(gqb gqbVar) {
        rbe rbeVar = new rbe();
        rbeVar.id = getMessagesController().s1(this.L);
        rbeVar.birthday = gqbVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(rbeVar, new fg(this, (byte) 15));
    }

    public final void l0(qzc qzcVar) {
        this.U = null;
        p0(null, null, null, null, null, 0.0d, 2);
        qzc b2 = getMessagesController().b2(Long.valueOf(this.L));
        b2.photo.personal = false;
        rzc c2 = gj7.w1(this.currentAccount).c2(this.L);
        if (c2 != null) {
            c2.personal_photo = null;
            c2.flags &= -2097153;
            getMessagesStorage().q2(c2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            b2.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = og4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(arrayList, 1000, false, null, false);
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
        arrayList2.add(qzcVar);
        getMessagesStorage().r1(arrayList2, null, false, true);
        s0();
        getNotificationCenter().k(yv7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void m0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.j1()));
            yv7.f(this.currentAccount).k(yv7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void n0(TLRPC.PhotoSize photoSize, p3c p3cVar, p3c p3cVar2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        ou5 ou5Var = this.T;
        if (ou5Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            jr5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    e eVar2 = lastFragment;
                    if (yv1Var.a() == this.L && yv1Var.k4 == 0) {
                        yv1Var.Db(false, null);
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
        if (p3cVar == null && p3cVar2 == null) {
            this.e.m(yt5.e(this.U), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
            if (this.W == 2) {
                q0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                vfa.B(this.currentAccount);
                tL_messageService.random_id = vfa.D();
                tL_messageService.dialog_id = this.L;
                tL_messageService.unread = true;
                tL_messageService.out = true;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                tic ticVar = new tic();
                tL_messageService.from_id = ticVar;
                ticVar.user_id = getUserConfig().e();
                tL_messageService.flags |= 256;
                tic ticVar2 = new tic();
                tL_messageService.peer_id = ticVar2;
                ticVar2.user_id = this.L;
                tL_messageService.date = getConnectionsManager().getCurrentTime();
                sec secVar = new sec();
                tL_messageService.action = secVar;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                secVar.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                secVar.photo.sizes.add(photoSize2);
                secVar.video = z;
                secVar.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                xa7 xa7Var = new xa7(this.currentAccount, tL_messageService, false, false);
                this.d0 = xa7Var;
                arrayList2.add(xa7Var);
                new ArrayList().add(tL_messageService);
                gj7.w1(this.currentAccount).G5(0, this.L, arrayList2);
                getMessagesController().t4.put(tL_messageService.local_id, ou5Var);
            }
        } else {
            qzc b2 = getMessagesController().b2(Long.valueOf(this.L));
            if (this.d0 == null && b2 != null) {
                boolean z2 = p3cVar2 != null;
                b2.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                b2.photo = tL_userProfilePhoto;
                tL_userProfilePhoto.personal = true;
                tL_userProfilePhoto.photo_id = 0L;
                tL_userProfilePhoto.has_video = z2;
                if (photoSize != null) {
                    tL_userProfilePhoto.photo_small = photoSize.location;
                }
                if (photoSize2 != null) {
                    tL_userProfilePhoto.photo_big = photoSize2.location;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(b2);
                getMessagesStorage().r1(arrayList3, null, false, true);
                getNotificationCenter().k(yv7.e0, new Object[0]);
                yv7 notificationCenter = getNotificationCenter();
                int i2 = gj7.A5;
                notificationCenter.k(2, 2);
            }
            p0(this.U, photoSize2.location, p3cVar, p3cVar2, videoSize, d, this.W);
            q0(false, true);
        }
        s0();
    }

    public final void o0(TLRPC.FileLocation fileLocation, p3c p3cVar, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation == null && p3cVar == null) || tLObject == null) {
                return;
            }
            vgd vgdVar = (vgd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = vgdVar.photo.sizes;
            qzc b2 = getMessagesController().b2(Long.valueOf(this.L));
            rzc c2 = gj7.w1(this.currentAccount).c2(this.L);
            if (c2 != null) {
                c2.personal_photo = vgdVar.photo;
                c2.flags |= TLObject.FLAG_21;
                getMessagesStorage().q2(c2, true);
            }
            if (b2 != null) {
                TLRPC.PhotoSize y = og4.y(arrayList, 100, false, null, false);
                TLRPC.PhotoSize y2 = og4.y(arrayList, 1000, false, null, false);
                if (y != null && fileLocation != null) {
                    og4.I(this.currentAccount);
                    File M = og4.M(y, null, true, true);
                    og4.I(this.currentAccount);
                    og4.M(fileLocation, null, true, true).renameTo(M);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String k = emb.k(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(y.location.volume_id);
                    sb2.append("_");
                    xt5.z().P(k, emb.k(sb2, y.location.local_id, "@50_50"), yt5.l(this.currentAccount, 1, b2));
                }
                if (y2 != null && fileLocation2 != null) {
                    og4.I(this.currentAccount);
                    File M2 = og4.M(y2, null, true, true);
                    og4.I(this.currentAccount);
                    og4.M(fileLocation2, null, true, true).renameTo(M2);
                }
                ci8.a(vgdVar.photo, b2, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(b2);
                getMessagesStorage().r1(arrayList2, null, false, true);
                getMessagesController().W0(this.L);
                getNotificationCenter().k(yv7.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        u41.b0(this).V(arrayList2, nm.X2(ki6.a0("UserCustomPhotoSeted", null, 2131743192, b2.first_name)), null, null).j();
                    } else {
                        u41.b0(this).V(arrayList2, nm.X2(ki6.a0("UserCustomPhotoSeted", null, 2131743192, b2.first_name)), null, null).j();
                    }
                }
            }
            this.U = null;
            s0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yv7.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        this.O = gj7.w1(this.currentAccount).c4.getBoolean("dialog_bar_exception" + this.L, false);
        qzc b2 = this.L != 0 ? getMessagesController().b2(Long.valueOf(this.L)) : null;
        ou5 ou5Var = this.T;
        if (ou5Var != null) {
            ou5Var.a = this;
            ou5Var.b = this;
        }
        this.K = gj7.w1(this.currentAccount).W0(this.L);
        return b2 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.k3);
        ou5 ou5Var = this.T;
        if (ou5Var != null) {
            ou5Var.c();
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
        qzc b2;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
                return;
            }
            this.n.p(b2);
            this.e.invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // nu5
    public final void p(final p3c p3cVar, final p3c p3cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() { // from class: qv2
            @Override // java.lang.Runnable
            public final void run() {
                bw2.this.n0(photoSize2, p3cVar, p3cVar2, photoSize, videoSize, d, z);
            }
        });
    }

    public final void p0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, p3c p3cVar, final p3c p3cVar2, TLRPC.VideoSize videoSize, double d, final int i) {
        d9e d9eVar = new d9e();
        d9eVar.user_id = getMessagesController().s1(this.L);
        if (p3cVar != null) {
            d9eVar.file = p3cVar;
            d9eVar.flags |= 1;
        }
        if (p3cVar2 != null) {
            d9eVar.video = p3cVar2;
            int i2 = d9eVar.flags;
            d9eVar.video_start_ts = d;
            d9eVar.flags = i2 | 6;
        }
        if (videoSize != null) {
            d9eVar.flags |= 32;
            d9eVar.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            d9eVar.suggest = true;
            d9eVar.flags |= 8;
        } else {
            d9eVar.save = true;
            d9eVar.flags |= 16;
        }
        getConnectionsManager().sendRequest(d9eVar, new RequestDelegate() { // from class: tv2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new vv2(bw2.this, fileLocation, p3cVar2, tLObject, fileLocation2, i));
            }
        });
    }

    public final void q0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<t91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<t91, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new y7((Object) this, z, (byte) 23));
        this.x.start();
    }

    public final void r0() {
        qzc b2;
        if (this.f == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(j0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(ki6.M0(2131748044, null));
        } else {
            textView.setText(sf8.g().f("+" + j0()));
        }
        this.h.setText(ki6.d0(this.currentAccount, b2, null, null));
        if (this.U == null) {
            cg0 cg0Var = this.e;
            sd0 sd0Var = new sd0(0, b2);
            this.n = sd0Var;
            cg0Var.g(b2, sd0Var);
        }
    }

    public final void s0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(this.L));
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.X) != null) {
            this.Y.m(yt5.i(og4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        sd0 sd0Var = this.n;
        if (sd0Var == null) {
            sd0Var = new sd0(0, b2);
            this.n = sd0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        cg0 cg0Var = this.e;
        if (fileLocation == null) {
            cg0Var.g(b2, sd0Var);
        } else {
            cg0Var.m(yt5.e(fileLocation), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public bw2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new ou5(0, true, true);
    }
}

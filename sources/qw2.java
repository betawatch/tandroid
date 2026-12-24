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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_photos_uploadContactProfilePhoto;
import org.telegram.tlgen.TLMethod_users_suggestBirthday;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qw2 extends e implements tw7, uu5 {
    public gxb E;
    public ow2 F;
    public gxb G;
    public yj7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public pw2 P;
    public final vu5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public mf0 V;
    public FrameLayout W;
    public pmc X;
    public boolean Y;
    public boolean Z;
    public gxa a;
    public fc7 a0;
    public bx3 b;
    public bx3 c;
    public bx3 d;
    public mf0 e;
    public TextView f;
    public TextView h;
    public ad0 n;
    public final k0c r;
    public RadialProgressView s;
    public k91 w;
    public AnimatorSet x;
    public gxb y;

    public qw2(Bundle bundle, k0c k0cVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = k0cVar;
        this.Q = new vu5(0, true, true);
    }

    @Override // uu5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // uu5
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override // uu5
    public final void T() {
        bm.g3(new ew2(this, (byte) 0));
    }

    @Override // uu5
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.g3(new Runnable() { // from class: fw2
            @Override // java.lang.Runnable
            public final void run() {
                qw2.this.f0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.f6));
        hashSet.add(Integer.valueOf(p0c.e6));
        hashSet.add(Integer.valueOf(p0c.B6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
    }

    public final String b0() {
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
        return (Z1 == null || TextUtils.isEmpty(Z1.phone)) ? this.M : Z1.phone;
    }

    public final /* synthetic */ void c0(TL_account.TL_birthday tL_birthday) {
        TLMethod_users_suggestBirthday tLMethod_users_suggestBirthday = new TLMethod_users_suggestBirthday();
        tLMethod_users_suggestBirthday.id = getMessagesController().q1(this.I);
        tLMethod_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_suggestBirthday, new tf(this, (byte) 15));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.J;
        dxa dxaVar = this.simpleActionBar;
        if (z) {
            dxaVar.setTitle(wi6.M0(2131747945, null));
        } else {
            dxaVar.setTitle(wi6.M0(2131751238, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw2(this));
        this.a = this.simpleActionBar.C(1, wi6.M0(this.J ? 2131751709 : 2131745536, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i = p0c.X5;
        k0c k0cVar = this.r;
        r1c.h(i, k0cVar, frameLayout2);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(32.0f));
        this.W.addView(this.e, n6f.d(64, 64.0f, (wi6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        k91 k91Var = new k91(this, context, paint, (byte) 5);
        this.w = k91Var;
        this.W.addView(k91Var, n6f.d(64, 64.0f, (wi6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b2 = 0;
        this.s.setNoProgress(false);
        this.W.addView(this.s, n6f.d(64, 64.0f, (wi6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        i0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        r1c.X(textView, p0c.A6, k0cVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(wi6.a0 ? 5 : 3);
        this.f.setTypeface(bm.o());
        FrameLayout frameLayout3 = this.W;
        TextView textView3 = this.f;
        boolean z2 = wi6.a0;
        TextView m = vu8.m(frameLayout3, textView3, n6f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = m;
        r1c.X(m, p0c.u6, k0cVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(wi6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.W;
        TextView textView4 = this.h;
        boolean z3 = wi6.a0;
        frameLayout4.addView(textView4, n6f.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        bx3 bx3Var = new bx3(context, wi6.M0(2131750645, null), false, false, -1, this.r);
        this.b = bx3Var;
        bx3Var.d.setImeOptions(5);
        r1c.h(i, k0cVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jw2
            public final /* synthetic */ qw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b2;
                qw2 qw2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            qw2Var.c.d.requestFocus();
                            ax3 ax3Var = qw2Var.c.d;
                            ax3Var.setSelection(ax3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            qw2Var.a.performClick();
                        } else if (i2 == 5) {
                            qw2Var.d.d.requestFocus();
                            qw2Var.d.d.setSelection(qw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            qw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new nw2());
        this.b.setText(this.N);
        bx3 bx3Var2 = new bx3(context, wi6.M0(2131748701, null), false, false, -1, this.r);
        this.c = bx3Var2;
        bx3Var2.d.setImeOptions(5);
        r1c.h(i, k0cVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jw2
            public final /* synthetic */ qw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                qw2 qw2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            qw2Var.c.d.requestFocus();
                            ax3 ax3Var = qw2Var.c.d;
                            ax3Var.setSelection(ax3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            qw2Var.a.performClick();
                        } else if (i2 == 5) {
                            qw2Var.d.d.requestFocus();
                            qw2Var.d.d.setSelection(qw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            qw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.O);
        bx3 bx3Var3 = new bx3(context, wi6.M0(2131754388, null), true, true, getMessagesController().n4.L.f(), this.r);
        this.d = bx3Var3;
        r1c.G(bx3Var3.d, p0c.Rc, k0cVar);
        this.d.d.setImeOptions(6);
        r1c.h(i, k0cVar, this.d);
        final byte b3 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jw2
            public final /* synthetic */ qw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b32 = b3;
                qw2 qw2Var = this.b;
                switch (b32) {
                    case 0:
                        if (i2 == 5) {
                            qw2Var.c.d.requestFocus();
                            ax3 ax3Var = qw2Var.c.d;
                            ax3Var.setSelection(ax3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            qw2Var.a.performClick();
                        } else if (i2 == 5) {
                            qw2Var.d.d.requestFocus();
                            qw2Var.d.d.setSelection(qw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            qw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.J) {
            final TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
            gxb gxbVar = new gxb(context, k0cVar);
            this.y = gxbVar;
            gxbVar.o(R.drawable.msg_addphoto, wi6.a0(null, null, 2131743875, Z1.first_name), true);
            this.y.setBackground(p0c.K0(k0cVar, true));
            gxb gxbVar2 = this.y;
            int i2 = p0c.p6;
            int i3 = p0c.o6;
            gxbVar2.g(i2, i3);
            final cd9 cd9Var = new cd9(R.raw.photo_suggest_icon, bm.M(50.0f), bm.M(50.0f), false, null);
            this.y.e.setTranslationX(-bm.M(8.0f));
            this.y.e.setAnimation(cd9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: lw2
                public final /* synthetic */ qw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    final cd9 cd9Var2 = cd9Var;
                    TLRPC.User user = Z1;
                    final qw2 qw2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            qw2Var.S = (byte) 1;
                            vu5 vu5Var = qw2Var.Q;
                            vu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            vu5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: hw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    cd9 cd9Var3 = cd9Var2;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            cd9Var2.I(0);
                            cd9Var2.L(43);
                            qw2Var.y.e.d();
                            break;
                        default:
                            qw2Var.S = (byte) 2;
                            vu5 vu5Var2 = qw2Var.Q;
                            vu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            vu5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: hw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    cd9 cd9Var3 = cd9Var2;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            cd9Var2.I(0);
                            cd9Var2.L(43);
                            qw2Var.E.e.d();
                            break;
                    }
                }
            });
            gxb gxbVar3 = new gxb(context, k0cVar);
            this.E = gxbVar3;
            gxbVar3.o(R.drawable.msg_addphoto, wi6.a0(null, null, 2131743156, Z1.first_name), false);
            this.E.setBackground(p0c.K0(k0cVar, true));
            this.E.g(i2, i3);
            final cd9 cd9Var2 = new cd9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
            this.E.e.setTranslationX(-bm.M(8.0f));
            this.E.e.setAnimation(cd9Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) { // from class: lw2
                public final /* synthetic */ qw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    final cd9 cd9Var22 = cd9Var2;
                    TLRPC.User user = Z1;
                    final qw2 qw2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            qw2Var.S = (byte) 1;
                            vu5 vu5Var = qw2Var.Q;
                            vu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            vu5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: hw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    cd9 cd9Var3 = cd9Var22;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            cd9Var22.I(0);
                            cd9Var22.L(43);
                            qw2Var.y.e.d();
                            break;
                        default:
                            qw2Var.S = (byte) 2;
                            vu5 vu5Var2 = qw2Var.Q;
                            vu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            vu5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: hw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    cd9 cd9Var3 = cd9Var22;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                break;
                                            } else {
                                                cd9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            cd9Var22.I(0);
                            cd9Var22.L(43);
                            qw2Var.E.e.d();
                            break;
                    }
                }
            });
            this.V = new mf0(context);
            this.F = new ow2(this, context, k0cVar);
            ad0 ad0Var = this.n;
            if (ad0Var == null) {
                ad0Var = new ad0(0, Z1);
                this.n = ad0Var;
            }
            this.V.g(Z1.photo, ad0Var);
            this.F.addView(this.V, n6f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(wi6.M0(2131745677, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(p0c.K0(k0cVar, true));
            this.F.g(i2, i3);
            this.F.setOnClickListener(new c0(this, context, Z1, (byte) 26));
            gxb gxbVar4 = new gxb(context, k0cVar);
            this.G = gxbVar4;
            gxbVar4.o(R.drawable.menu_birthday, wi6.a0(null, null, 2131743155, new Object[0]), false);
            this.G.setBackground(p0c.K0(k0cVar, true));
            this.G.g(i2, i3);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(bm.M(4.0f));
            this.G.setOnClickListener(new cd1((Object) this, (Object) Z1, (byte) 24));
            TLRPC.UserFull a2 = getMessagesController().a2(this.I);
            if (a2 != null) {
                TLRPC.Photo photo = a2.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = a2.fallback_photo;
                }
            }
            k0();
        }
        pmc pmcVar = new pmc(this, new ka2(this, (byte) 10), new uv2(this, b), null);
        this.X = pmcVar;
        pmcVar.z1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new lk1(this, frameLayout, b3));
        frameLayout.addView(this.X, n6f.e(-1, -1, xw7.D1));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.g3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // uu5
    public final boolean d() {
        return this.T != 1;
    }

    public final void d0(TLRPC.User user) {
        this.R = null;
        h0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
        Z1.photo.personal = false;
        TLRPC.UserFull a2 = pk7.u1(this.currentAccount).a2(this.I);
        if (a2 != null) {
            a2.personal_photo = null;
            a2.flags &= -2097153;
            getMessagesStorage().p2(a2, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            Z1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = uf4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(arrayList, 1000, false, null, false);
            if (y != null) {
                Z1.photo.photo_small = y.location;
            }
            if (y2 != null) {
                Z1.photo.photo_big = y2.location;
            }
        } else {
            Z1.photo = null;
            Z1.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().q1(arrayList2, null, false, true);
        k0();
        getNotificationCenter().k(xw7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yj7 yj7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pk7.w5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            j0();
            return;
        }
        if (i == xw7.k3 && (yj7Var = (yj7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(yj7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.U = (TLRPC.Photo) arrayList.get(0);
                k0();
            }
        }
    }

    public final void e0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.i1()));
            xw7.f(this.currentAccount).k(xw7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void f0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        vu5 vu5Var = this.Q;
        if (vu5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            tr5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar;
                    e eVar2 = lastFragment;
                    if (zv1Var.a() == this.I && zv1Var.h4 == 0) {
                        zv1Var.rb(false, null);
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
        if (inputFile == null && inputFile2 == null) {
            this.e.n(gu5.e(this.R), "50_50", this.n, getMessagesController().Z1(Long.valueOf(this.I)));
            if (this.T == 2) {
                i0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                pia.B(this.currentAccount);
                tL_messageService.random_id = pia.D();
                tL_messageService.dialog_id = this.I;
                tL_messageService.unread = true;
                tL_messageService.out = true;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_messageService.from_id = tL_peerUser;
                tL_peerUser.user_id = getUserConfig().e();
                tL_messageService.flags |= 256;
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_messageService.peer_id = tL_peerUser2;
                tL_peerUser2.user_id = this.I;
                tL_messageService.date = getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = new TLRPC.TL_messageActionSuggestProfilePhoto();
                tL_messageService.action = tL_messageActionSuggestProfilePhoto;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                tL_messageActionSuggestProfilePhoto.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                tL_messageActionSuggestProfilePhoto.photo.sizes.add(photoSize2);
                tL_messageActionSuggestProfilePhoto.video = z;
                tL_messageActionSuggestProfilePhoto.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                fc7 fc7Var = new fc7(this.currentAccount, tL_messageService, false, false);
                this.a0 = fc7Var;
                arrayList2.add(fc7Var);
                new ArrayList().add(tL_messageService);
                pk7.u1(this.currentAccount).C5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, vu5Var);
            }
        } else {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
            if (this.a0 == null && Z1 != null) {
                boolean z2 = inputFile2 != null;
                Z1.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                Z1.photo = tL_userProfilePhoto;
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
                arrayList3.add(Z1);
                getMessagesStorage().q1(arrayList3, null, false, true);
                getNotificationCenter().k(xw7.e0, new Object[0]);
                xw7 notificationCenter = getNotificationCenter();
                int i2 = pk7.w5;
                notificationCenter.k(2, 2);
            }
            h0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            i0(false, true);
        }
        k0();
    }

    public final void g0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation == null && inputFile == null) || tLObject == null) {
                return;
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
            TLRPC.UserFull a2 = pk7.u1(this.currentAccount).a2(this.I);
            if (a2 != null) {
                a2.personal_photo = tL_photos_photo.photo;
                a2.flags |= TLObject.FLAG_21;
                getMessagesStorage().p2(a2, true);
            }
            if (Z1 != null) {
                TLRPC.PhotoSize y = uf4.y(arrayList, 100, false, null, false);
                TLRPC.PhotoSize y2 = uf4.y(arrayList, 1000, false, null, false);
                if (y != null && fileLocation != null) {
                    uf4.I(this.currentAccount);
                    File M = uf4.M(y, null, true, true);
                    uf4.I(this.currentAccount);
                    uf4.M(fileLocation, null, true, true).renameTo(M);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String l = nu9.l(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(y.location.volume_id);
                    sb2.append("_");
                    fu5.z().P(l, nu9.l(sb2, y.location.local_id, "@50_50"), gu5.l(this.currentAccount, 1, Z1));
                }
                if (y2 != null && fileLocation2 != null) {
                    uf4.I(this.currentAccount);
                    File M2 = uf4.M(y2, null, true, true);
                    uf4.I(this.currentAccount);
                    uf4.M(fileLocation2, null, true, true).renameTo(M2);
                }
                bk8.a(tL_photos_photo.photo, Z1, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Z1);
                getMessagesStorage().q1(arrayList2, null, false, true);
                getMessagesController().U0(this.I);
                getNotificationCenter().k(xw7.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        j41.b0(this).V(arrayList2, bm.W2(wi6.a0("UserCustomPhotoSeted", null, 2131743220, Z1.first_name)), null, null).j();
                    } else {
                        j41.b0(this).V(arrayList2, bm.W2(wi6.a0("UserCustomPhotoSeted", null, 2131743220, Z1.first_name)), null, null).j();
                    }
                }
            }
            this.R = null;
            k0();
        }
    }

    @Override // uu5
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override // uu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final k0c getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLMethod_photos_uploadContactProfilePhoto tLMethod_photos_uploadContactProfilePhoto = new TLMethod_photos_uploadContactProfilePhoto();
        tLMethod_photos_uploadContactProfilePhoto.user_id = getMessagesController().q1(this.I);
        if (inputFile != null) {
            tLMethod_photos_uploadContactProfilePhoto.file = inputFile;
            tLMethod_photos_uploadContactProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tLMethod_photos_uploadContactProfilePhoto.video = inputFile2;
            int i2 = tLMethod_photos_uploadContactProfilePhoto.flags;
            tLMethod_photos_uploadContactProfilePhoto.video_start_ts = d;
            tLMethod_photos_uploadContactProfilePhoto.flags = i2 | 6;
        }
        if (videoSize != null) {
            tLMethod_photos_uploadContactProfilePhoto.flags |= 32;
            tLMethod_photos_uploadContactProfilePhoto.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            tLMethod_photos_uploadContactProfilePhoto.suggest = true;
            tLMethod_photos_uploadContactProfilePhoto.flags |= 8;
        } else {
            tLMethod_photos_uploadContactProfilePhoto.save = true;
            tLMethod_photos_uploadContactProfilePhoto.flags |= 16;
        }
        getConnectionsManager().sendRequest(tLMethod_photos_uploadContactProfilePhoto, new RequestDelegate() { // from class: iw2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.g3(new kw2(qw2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    public final void i0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<k91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<k91, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new a8((byte) 23, (Object) this, z));
        this.x.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TLRPC.User Z1;
        if (this.f == null || (Z1 = getMessagesController().Z1(Long.valueOf(this.I))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(b0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(wi6.M0(2131748072, null));
        } else {
            textView.setText(mh8.g().f("+" + b0()));
        }
        this.h.setText(wi6.d0(this.currentAccount, Z1, null, null));
        if (this.R == null) {
            mf0 mf0Var = this.e;
            ad0 ad0Var = new ad0(0, Z1);
            this.n = ad0Var;
            mf0Var.g(Z1, ad0Var);
        }
    }

    public final void k0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(gu5.i(uf4.y(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        ad0 ad0Var = this.n;
        if (ad0Var == null) {
            ad0Var = new ad0(0, Z1);
            this.n = ad0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        mf0 mf0Var = this.e;
        if (fileLocation == null) {
            mf0Var.g(Z1, ad0Var);
        } else {
            mf0Var.n(gu5.e(fileLocation), "50_50", this.n, getMessagesController().Z1(Long.valueOf(this.I)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, xw7.k3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        this.L = pk7.u1(this.currentAccount).Z3.getBoolean("dialog_bar_exception" + this.I, false);
        TLRPC.User Z1 = this.I != 0 ? getMessagesController().Z1(Long.valueOf(this.I)) : null;
        vu5 vu5Var = this.Q;
        if (vu5Var != null) {
            vu5Var.a = this;
            vu5Var.b = this;
        }
        this.H = pk7.u1(this.currentAccount).U0(this.I);
        return Z1 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.k3);
        vu5 vu5Var = this.Q;
        if (vu5Var != null) {
            vu5Var.c();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.Q.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        j0();
        this.Q.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        TLRPC.User Z1;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (Z1 = getMessagesController().Z1(Long.valueOf(this.I))) == null) {
                return;
            }
            this.n.q(Z1);
            this.e.invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // uu5
    public final boolean x() {
        return false;
    }

    public qw2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new vu5(0, true, true);
    }
}

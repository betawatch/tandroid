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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dw2 extends e implements ut7, hs5 {
    public ksb E;
    public bw2 F;
    public ksb G;
    public zg7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public cw2 P;
    public final is5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public gf0 V;
    public FrameLayout W;
    public mhc X;
    public boolean Y;
    public boolean Z;
    public dta a;
    public k97 a0;
    public hw3 b;
    public hw3 c;
    public hw3 d;
    public gf0 e;
    public TextView f;
    public TextView h;
    public uc0 n;
    public final nvb r;
    public RadialProgressView s;
    public e91 w;
    public AnimatorSet x;
    public ksb y;

    public dw2(Bundle bundle, nvb nvbVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = nvbVar;
        this.Q = new is5(0, true, true);
    }

    @Override // hs5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // hs5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override // hs5
    public final void U() {
        ul.e3(new qv2(this, (byte) 0));
    }

    @Override // hs5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        ul.e3(new Runnable() { // from class: rv2
            @Override // java.lang.Runnable
            public final void run() {
                dw2.this.f0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.l6));
        hashSet.add(Integer.valueOf(svb.k6));
        hashSet.add(Integer.valueOf(svb.H6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
    }

    public final String b0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        return (X1 == null || TextUtils.isEmpty(X1.phone)) ? this.M : X1.phone;
    }

    public final /* synthetic */ void c0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new nf(this, (byte) 15));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.J;
        ata ataVar = this.simpleActionBar;
        if (z) {
            ataVar.setTitle(fg6.M0(2131748027, null));
        } else {
            ataVar.setTitle(fg6.M0(2131751240, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new zv2(this));
        this.a = this.simpleActionBar.C(1, fg6.M0(this.J ? 2131751711 : 2131745619, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i = svb.d6;
        nvb nvbVar = this.r;
        qwb.h(i, nvbVar, frameLayout2);
        gf0 gf0Var = new gf0(context);
        this.e = gf0Var;
        gf0Var.setRoundRadius(ul.M(32.0f));
        this.W.addView(this.e, n0f.d(64, 64.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        e91 e91Var = new e91((Object) this, context, (Object) paint, (byte) 6);
        this.w = e91Var;
        this.W.addView(e91Var, n0f.d(64, 64.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(ul.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b2 = 0;
        this.s.setNoProgress(false);
        this.W.addView(this.s, n0f.d(64, 64.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        i0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        qwb.X(textView, svb.G6, nvbVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(fg6.a0 ? 5 : 3);
        this.f.setTypeface(ul.o());
        FrameLayout frameLayout3 = this.W;
        TextView textView3 = this.f;
        boolean z2 = fg6.a0;
        TextView l = er8.l(frameLayout3, textView3, n0f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = l;
        qwb.X(l, svb.A6, nvbVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(fg6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.W;
        TextView textView4 = this.h;
        boolean z3 = fg6.a0;
        frameLayout4.addView(textView4, n0f.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        hw3 hw3Var = new hw3(context, fg6.M0(2131750647, null), false, false, -1, this.r);
        this.b = hw3Var;
        hw3Var.d.setImeOptions(5);
        qwb.h(i, nvbVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: vv2
            public final /* synthetic */ dw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b2;
                dw2 dw2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            dw2Var.c.d.requestFocus();
                            gw3 gw3Var = dw2Var.c.d;
                            gw3Var.setSelection(gw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            dw2Var.a.performClick();
                        } else if (i2 == 5) {
                            dw2Var.d.d.requestFocus();
                            dw2Var.d.d.setSelection(dw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            dw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new aw2());
        this.b.setText(this.N);
        hw3 hw3Var2 = new hw3(context, fg6.M0(2131748776, null), false, false, -1, this.r);
        this.c = hw3Var2;
        hw3Var2.d.setImeOptions(5);
        qwb.h(i, nvbVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: vv2
            public final /* synthetic */ dw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                dw2 dw2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            dw2Var.c.d.requestFocus();
                            gw3 gw3Var = dw2Var.c.d;
                            gw3Var.setSelection(gw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            dw2Var.a.performClick();
                        } else if (i2 == 5) {
                            dw2Var.d.d.requestFocus();
                            dw2Var.d.d.setSelection(dw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            dw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.O);
        hw3 hw3Var3 = new hw3(context, fg6.M0(2131754388, null), true, true, getMessagesController().n4.G.f(), this.r);
        this.d = hw3Var3;
        qwb.G(hw3Var3.d, svb.Xc, nvbVar);
        this.d.d.setImeOptions(6);
        qwb.h(i, nvbVar, this.d);
        final byte b3 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: vv2
            public final /* synthetic */ dw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b32 = b3;
                dw2 dw2Var = this.b;
                switch (b32) {
                    case 0:
                        if (i2 == 5) {
                            dw2Var.c.d.requestFocus();
                            gw3 gw3Var = dw2Var.c.d;
                            gw3Var.setSelection(gw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            dw2Var.a.performClick();
                        } else if (i2 == 5) {
                            dw2Var.d.d.requestFocus();
                            dw2Var.d.d.setSelection(dw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            dw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            ksb ksbVar = new ksb(context, nvbVar);
            this.y = ksbVar;
            ksbVar.o(R.drawable.msg_addphoto, fg6.a0(null, null, 2131743993, X1.first_name), true);
            this.y.setBackground(svb.L0(nvbVar, true));
            ksb ksbVar2 = this.y;
            int i2 = svb.v6;
            int i3 = svb.u6;
            ksbVar2.g(i2, i3);
            final d99 d99Var = new d99(R.raw.photo_suggest_icon, ul.M(50.0f), ul.M(50.0f), false, null);
            this.y.e.setTranslationX(-ul.M(8.0f));
            this.y.e.setAnimation(d99Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: xv2
                public final /* synthetic */ dw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    final d99 d99Var2 = d99Var;
                    TLRPC.User user = X1;
                    final dw2 dw2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            dw2Var.S = (byte) 1;
                            is5 is5Var = dw2Var.Q;
                            is5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            is5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new uc((byte) 10), new DialogInterface.OnDismissListener() { // from class: tv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    d99 d99Var3 = d99Var2;
                                    dw2 dw2Var2 = dw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(86);
                                                dw2Var2.E.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(85);
                                                dw2Var2.y.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            d99Var2.I(0);
                            d99Var2.L(43);
                            dw2Var.y.e.d();
                            break;
                        default:
                            dw2Var.S = (byte) 2;
                            is5 is5Var2 = dw2Var.Q;
                            is5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            is5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new uc((byte) 10), new DialogInterface.OnDismissListener() { // from class: tv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    d99 d99Var3 = d99Var2;
                                    dw2 dw2Var2 = dw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(86);
                                                dw2Var2.E.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(85);
                                                dw2Var2.y.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            d99Var2.I(0);
                            d99Var2.L(43);
                            dw2Var.E.e.d();
                            break;
                    }
                }
            });
            ksb ksbVar3 = new ksb(context, nvbVar);
            this.E = ksbVar3;
            ksbVar3.o(R.drawable.msg_addphoto, fg6.a0(null, null, 2131743276, X1.first_name), false);
            this.E.setBackground(svb.L0(nvbVar, true));
            this.E.g(i2, i3);
            final d99 d99Var2 = new d99(R.raw.camera_outline, ul.M(50.0f), ul.M(50.0f), false, null);
            this.E.e.setTranslationX(-ul.M(8.0f));
            this.E.e.setAnimation(d99Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) { // from class: xv2
                public final /* synthetic */ dw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    final d99 d99Var22 = d99Var2;
                    TLRPC.User user = X1;
                    final dw2 dw2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            dw2Var.S = (byte) 1;
                            is5 is5Var = dw2Var.Q;
                            is5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            is5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new uc((byte) 10), new DialogInterface.OnDismissListener() { // from class: tv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    d99 d99Var3 = d99Var22;
                                    dw2 dw2Var2 = dw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(86);
                                                dw2Var2.E.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(85);
                                                dw2Var2.y.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            d99Var22.I(0);
                            d99Var22.L(43);
                            dw2Var.y.e.d();
                            break;
                        default:
                            dw2Var.S = (byte) 2;
                            is5 is5Var2 = dw2Var.Q;
                            is5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            is5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new uc((byte) 10), new DialogInterface.OnDismissListener() { // from class: tv2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    d99 d99Var3 = d99Var22;
                                    dw2 dw2Var2 = dw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(86);
                                                dw2Var2.E.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!dw2Var2.Q.g()) {
                                                d99Var3.L(85);
                                                dw2Var2.y.e.d();
                                                break;
                                            } else {
                                                d99Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            d99Var22.I(0);
                            d99Var22.L(43);
                            dw2Var.E.e.d();
                            break;
                    }
                }
            });
            this.V = new gf0(context);
            this.F = new bw2(this, context, nvbVar);
            uc0 uc0Var = this.n;
            if (uc0Var == null) {
                uc0Var = new uc0(0, X1);
                this.n = uc0Var;
            }
            this.V.g(X1.photo, uc0Var);
            this.F.addView(this.V, n0f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(fg6.M0(2131745760, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(svb.L0(nvbVar, true));
            this.F.g(i2, i3);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            ksb ksbVar4 = new ksb(context, nvbVar);
            this.G = ksbVar4;
            ksbVar4.o(R.drawable.menu_birthday, fg6.a0(null, null, 2131743275, new Object[0]), false);
            this.G.setBackground(svb.L0(nvbVar, true));
            this.G.g(i2, i3);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(ul.M(4.0f));
            this.G.setOnClickListener(new xc1((Object) this, (Object) X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            k0();
        }
        mhc mhcVar = new mhc(this, new ga2(this, (byte) 10), new yv2(this, b2), null);
        this.X = mhcVar;
        mhcVar.y1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new ik1(this, frameLayout, b3));
        frameLayout.addView(this.X, n0f.e(-1, -1, yt7.D1));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.h3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TLRPC.User user) {
        this.R = null;
        h0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = qh7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().m2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = df4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = df4.x(arrayList, 1000, false, null, false);
            if (x != null) {
                X1.photo.photo_small = x.location;
            }
            if (x2 != null) {
                X1.photo.photo_big = x2.location;
            }
        } else {
            X1.photo = null;
            X1.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().o1(arrayList2, null, false, true);
        k0();
        getNotificationCenter().k(yt7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zg7 zg7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = qh7.w5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            j0();
            return;
        }
        if (i == yt7.h3 && (zg7Var = (zg7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(zg7Var.b);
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

    @Override // hs5
    public final boolean e() {
        return this.T != 1;
    }

    public final void e0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.f1()));
            yt7.f(this.currentAccount).k(yt7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void f0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        is5 is5Var = this.Q;
        if (is5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            fp5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar;
                    e eVar2 = lastFragment;
                    if (gw1Var.a() == this.I && gw1Var.g4 == 0) {
                        gw1Var.sb(false, null);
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
            this.e.n(sr5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                i0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                vea.B(this.currentAccount);
                tL_messageService.random_id = vea.D();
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
                k97 k97Var = new k97(this.currentAccount, tL_messageService, false, false);
                this.a0 = k97Var;
                arrayList2.add(k97Var);
                new ArrayList().add(tL_messageService);
                qh7.s1(this.currentAccount).A5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, is5Var);
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            if (this.a0 == null && X1 != null) {
                boolean z2 = inputFile2 != null;
                X1.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                X1.photo = tL_userProfilePhoto;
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
                arrayList3.add(X1);
                getMessagesStorage().o1(arrayList3, null, false, true);
                getNotificationCenter().k(yt7.e0, new Object[0]);
                yt7 notificationCenter = getNotificationCenter();
                int i2 = qh7.w5;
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
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            TLRPC.UserFull Y1 = qh7.s1(this.currentAccount).Y1(this.I);
            if (Y1 != null) {
                Y1.personal_photo = tL_photos_photo.photo;
                Y1.flags |= TLObject.FLAG_21;
                getMessagesStorage().m2(Y1, true);
            }
            if (X1 != null) {
                TLRPC.PhotoSize x = df4.x(arrayList, 100, false, null, false);
                TLRPC.PhotoSize x2 = df4.x(arrayList, 1000, false, null, false);
                if (x != null && fileLocation != null) {
                    df4.H(this.currentAccount);
                    File L = df4.L(x, null, true, true);
                    df4.H(this.currentAccount);
                    df4.L(fileLocation, null, true, true).renameTo(L);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String l = to9.l(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(x.location.volume_id);
                    sb2.append("_");
                    rr5.z().P(l, to9.l(sb2, x.location.local_id, "@50_50"), sr5.l(this.currentAccount, 1, X1));
                }
                if (x2 != null && fileLocation2 != null) {
                    df4.H(this.currentAccount);
                    File L2 = df4.L(x2, null, true, true);
                    df4.H(this.currentAccount);
                    df4.L(fileLocation2, null, true, true).renameTo(L2);
                }
                jg8.a(tL_photos_photo.photo, X1, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(X1);
                getMessagesStorage().o1(arrayList2, null, false, true);
                getMessagesController().U0(this.I);
                getNotificationCenter().k(yt7.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        h41.b0(this).V(arrayList2, ul.U2(fg6.a0("UserCustomPhotoSeted", null, 2131743340, X1.first_name)), null, null).j();
                    } else {
                        h41.b0(this).V(arrayList2, ul.U2(fg6.a0("UserCustomPhotoSeted", null, 2131743340, X1.first_name)), null, null).j();
                    }
                }
            }
            this.R = null;
            k0();
        }
    }

    @Override // hs5
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override // hs5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final nvb getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLRPC.TL_photos_uploadContactProfilePhoto tL_photos_uploadContactProfilePhoto = new TLRPC.TL_photos_uploadContactProfilePhoto();
        tL_photos_uploadContactProfilePhoto.user_id = getMessagesController().o1(this.I);
        if (inputFile != null) {
            tL_photos_uploadContactProfilePhoto.file = inputFile;
            tL_photos_uploadContactProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tL_photos_uploadContactProfilePhoto.video = inputFile2;
            int i2 = tL_photos_uploadContactProfilePhoto.flags;
            tL_photos_uploadContactProfilePhoto.video_start_ts = d;
            tL_photos_uploadContactProfilePhoto.flags = i2 | 6;
        }
        if (videoSize != null) {
            tL_photos_uploadContactProfilePhoto.flags |= 32;
            tL_photos_uploadContactProfilePhoto.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            tL_photos_uploadContactProfilePhoto.suggest = true;
            tL_photos_uploadContactProfilePhoto.flags |= 8;
        } else {
            tL_photos_uploadContactProfilePhoto.save = true;
            tL_photos_uploadContactProfilePhoto.flags |= 16;
        }
        getConnectionsManager().sendRequest(tL_photos_uploadContactProfilePhoto, new RequestDelegate() { // from class: uv2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                ul.e3(new wv2(dw2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<e91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<e91, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new a8((byte) 24, (Object) this, z));
        this.x.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TLRPC.User X1;
        if (this.f == null || (X1 = getMessagesController().X1(Long.valueOf(this.I))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(b0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(fg6.M0(2131748154, null));
        } else {
            textView.setText(ud8.g().f("+" + b0()));
        }
        this.h.setText(fg6.d0(this.currentAccount, X1, null, null));
        if (this.R == null) {
            gf0 gf0Var = this.e;
            uc0 uc0Var = new uc0(0, X1);
            this.n = uc0Var;
            gf0Var.g(X1, uc0Var);
        }
    }

    public final void k0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(sr5.i(df4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        uc0 uc0Var = this.n;
        if (uc0Var == null) {
            uc0Var = new uc0(0, X1);
            this.n = uc0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        gf0 gf0Var = this.e;
        if (fileLocation == null) {
            gf0Var.g(X1, uc0Var);
        } else {
            gf0Var.n(sr5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, yt7.h3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        this.L = qh7.s1(this.currentAccount).Z3.getBoolean("dialog_bar_exception" + this.I, false);
        TLRPC.User X1 = this.I != 0 ? getMessagesController().X1(Long.valueOf(this.I)) : null;
        is5 is5Var = this.Q;
        if (is5Var != null) {
            is5Var.a = this;
            is5Var.b = this;
        }
        this.H = qh7.s1(this.currentAccount).U0(this.I);
        return X1 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.h3);
        is5 is5Var = this.Q;
        if (is5Var != null) {
            is5Var.c();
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
        TLRPC.User X1;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (X1 = getMessagesController().X1(Long.valueOf(this.I))) == null) {
                return;
            }
            this.n.q(X1);
            this.e.invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // hs5
    public final boolean y() {
        return false;
    }

    public dw2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new is5(0, true, true);
    }
}

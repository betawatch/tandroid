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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lu2 extends e implements ap7, xo5 {
    public hnb E;
    public ju2 F;
    public hnb G;
    public ld7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public ku2 P;
    public final yo5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public de0 V;
    public FrameLayout W;
    public hcc X;
    public boolean Y;
    public boolean Z;
    public yna a;
    public y57 a0;
    public ju3 b;
    public ju3 c;
    public ju3 d;
    public de0 e;
    public TextView f;
    public TextView h;
    public rb0 n;
    public final kqb r;
    public RadialProgressView s;
    public b81 w;
    public AnimatorSet x;
    public hnb y;

    public lu2(Bundle bundle, kqb kqbVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = kqbVar;
        this.Q = new yo5(0, true, true);
    }

    @Override // xo5
    public final void G(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // xo5
    public final void N(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override // xo5
    public final void S() {
        gl.d3(new zt2(this, (byte) 0));
    }

    @Override // xo5
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        gl.d3(new Runnable() { // from class: au2
            @Override // java.lang.Runnable
            public final void run() {
                lu2.this.d0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    public final String Z() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        return (X1 == null || TextUtils.isEmpty(X1.phone)) ? this.M : X1.phone;
    }

    public final /* synthetic */ void a0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new xe(this, (byte) 15));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.l6));
        hashSet.add(Integer.valueOf(pqb.k6));
        hashSet.add(Integer.valueOf(pqb.H6));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
    }

    public final void b0(TLRPC.User user) {
        this.R = null;
        f0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = ce7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().l2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = tc4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(arrayList, 1000, false, null, false);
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
        getMessagesStorage().n1(arrayList2, null, false, true);
        i0();
        getNotificationCenter().k(ep7.c0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void c0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.e1()));
            ep7.f(this.currentAccount).k(ep7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.J;
        vna vnaVar = this.simpleActionBar;
        if (z) {
            vnaVar.setTitle(sc6.M0(2131748029, null));
        } else {
            vnaVar.setTitle(sc6.M0(2131751239, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new hu2(this));
        this.a = this.simpleActionBar.u(sc6.M0(this.J ? 2131751710 : 2131745666, null));
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i = pqb.d6;
        kqb kqbVar = this.r;
        nrb.h(i, kqbVar, frameLayout2);
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.setRoundRadius(gl.M(32.0f));
        this.W.addView(this.e, que.d(64, 64.0f, (sc6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b81 b81Var = new b81((Object) this, context, (Object) paint, (byte) 6);
        this.w = b81Var;
        this.W.addView(b81Var, que.d(64, 64.0f, (sc6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(gl.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b2 = 0;
        this.s.setNoProgress(false);
        this.W.addView(this.s, que.d(64, 64.0f, (sc6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        g0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        nrb.X(textView, pqb.G6, kqbVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(sc6.a0 ? 5 : 3);
        this.f.setTypeface(gl.o());
        FrameLayout frameLayout3 = this.W;
        TextView textView3 = this.f;
        boolean z2 = sc6.a0;
        TextView l = km8.l(frameLayout3, textView3, que.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = l;
        nrb.X(l, pqb.A6, kqbVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(sc6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.W;
        TextView textView4 = this.h;
        boolean z3 = sc6.a0;
        frameLayout4.addView(textView4, que.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        ju3 ju3Var = new ju3(context, sc6.M0(2131750646, null), false, false, -1, this.r);
        this.b = ju3Var;
        ju3Var.d.setImeOptions(5);
        nrb.h(i, kqbVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: eu2
            public final /* synthetic */ lu2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b2;
                lu2 lu2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            lu2Var.c.d.requestFocus();
                            iu3 iu3Var = lu2Var.c.d;
                            iu3Var.setSelection(iu3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            lu2Var.a.performClick();
                        } else if (i2 == 5) {
                            lu2Var.d.d.requestFocus();
                            lu2Var.d.d.setSelection(lu2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            lu2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new iu2());
        this.b.setText(this.N);
        ju3 ju3Var2 = new ju3(context, sc6.M0(2131748778, null), false, false, -1, this.r);
        this.c = ju3Var2;
        ju3Var2.d.setImeOptions(5);
        nrb.h(i, kqbVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: eu2
            public final /* synthetic */ lu2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                lu2 lu2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            lu2Var.c.d.requestFocus();
                            iu3 iu3Var = lu2Var.c.d;
                            iu3Var.setSelection(iu3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            lu2Var.a.performClick();
                        } else if (i2 == 5) {
                            lu2Var.d.d.requestFocus();
                            lu2Var.d.d.setSelection(lu2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            lu2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.O);
        ju3 ju3Var3 = new ju3(context, sc6.M0(2131754388, null), true, true, getMessagesController().l4.E.f(), this.r);
        this.d = ju3Var3;
        nrb.G(ju3Var3.d, pqb.Xc, kqbVar);
        this.d.d.setImeOptions(6);
        nrb.h(i, kqbVar, this.d);
        final byte b3 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: eu2
            public final /* synthetic */ lu2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b32 = b3;
                lu2 lu2Var = this.b;
                switch (b32) {
                    case 0:
                        if (i2 == 5) {
                            lu2Var.c.d.requestFocus();
                            iu3 iu3Var = lu2Var.c.d;
                            iu3Var.setSelection(iu3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            lu2Var.a.performClick();
                        } else if (i2 == 5) {
                            lu2Var.d.d.requestFocus();
                            lu2Var.d.d.setSelection(lu2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            lu2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            hnb hnbVar = new hnb(context, kqbVar);
            this.y = hnbVar;
            hnbVar.o(R.drawable.msg_addphoto, sc6.a0(null, null, 2131744043, X1.first_name), true);
            this.y.setBackground(pqb.K0(kqbVar, true));
            hnb hnbVar2 = this.y;
            int i2 = pqb.v6;
            int i3 = pqb.u6;
            hnbVar2.g(i2, i3);
            final j49 j49Var = new j49(R.raw.photo_suggest_icon, gl.M(50.0f), gl.M(50.0f), false, null);
            this.y.e.setTranslationX(-gl.M(8.0f));
            this.y.e.setAnimation(j49Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: gu2
                public final /* synthetic */ lu2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    final j49 j49Var2 = j49Var;
                    TLRPC.User user = X1;
                    final lu2 lu2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            lu2Var.S = (byte) 1;
                            yo5 yo5Var = lu2Var.Q;
                            yo5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            yo5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new jc((byte) 10), new DialogInterface.OnDismissListener() { // from class: cu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    j49 j49Var3 = j49Var2;
                                    lu2 lu2Var2 = lu2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(86);
                                                lu2Var2.E.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(85);
                                                lu2Var2.y.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            j49Var2.H(0);
                            j49Var2.K(43);
                            lu2Var.y.e.d();
                            break;
                        default:
                            lu2Var.S = (byte) 2;
                            yo5 yo5Var2 = lu2Var.Q;
                            yo5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            yo5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new jc((byte) 10), new DialogInterface.OnDismissListener() { // from class: cu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    j49 j49Var3 = j49Var2;
                                    lu2 lu2Var2 = lu2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(86);
                                                lu2Var2.E.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(85);
                                                lu2Var2.y.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            j49Var2.H(0);
                            j49Var2.K(43);
                            lu2Var.E.e.d();
                            break;
                    }
                }
            });
            hnb hnbVar3 = new hnb(context, kqbVar);
            this.E = hnbVar3;
            hnbVar3.o(R.drawable.msg_addphoto, sc6.a0(null, null, 2131743326, X1.first_name), false);
            this.E.setBackground(pqb.K0(kqbVar, true));
            this.E.g(i2, i3);
            final j49 j49Var2 = new j49(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
            this.E.e.setTranslationX(-gl.M(8.0f));
            this.E.e.setAnimation(j49Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) { // from class: gu2
                public final /* synthetic */ lu2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    final j49 j49Var22 = j49Var2;
                    TLRPC.User user = X1;
                    final lu2 lu2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            lu2Var.S = (byte) 1;
                            yo5 yo5Var = lu2Var.Q;
                            yo5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            yo5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new jc((byte) 10), new DialogInterface.OnDismissListener() { // from class: cu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    j49 j49Var3 = j49Var22;
                                    lu2 lu2Var2 = lu2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(86);
                                                lu2Var2.E.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(85);
                                                lu2Var2.y.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            j49Var22.H(0);
                            j49Var22.K(43);
                            lu2Var.y.e.d();
                            break;
                        default:
                            lu2Var.S = (byte) 2;
                            yo5 yo5Var2 = lu2Var.Q;
                            yo5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            yo5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new jc((byte) 10), new DialogInterface.OnDismissListener() { // from class: cu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    j49 j49Var3 = j49Var22;
                                    lu2 lu2Var2 = lu2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(86);
                                                lu2Var2.E.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!lu2Var2.Q.g()) {
                                                j49Var3.K(85);
                                                lu2Var2.y.e.d();
                                                break;
                                            } else {
                                                j49Var3.I(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            j49Var22.H(0);
                            j49Var22.K(43);
                            lu2Var.E.e.d();
                            break;
                    }
                }
            });
            this.V = new de0(context);
            this.F = new ju2(this, context, kqbVar);
            rb0 rb0Var = this.n;
            if (rb0Var == null) {
                rb0Var = new rb0(0, X1);
                this.n = rb0Var;
            }
            this.V.g(X1.photo, rb0Var);
            this.F.addView(this.V, que.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(sc6.M0(2131745807, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(pqb.K0(kqbVar, true));
            this.F.g(i2, i3);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            hnb hnbVar4 = new hnb(context, kqbVar);
            this.G = hnbVar4;
            hnbVar4.o(R.drawable.menu_birthday, sc6.a0(null, null, 2131743325, new Object[0]), false);
            this.G.setBackground(pqb.K0(kqbVar, true));
            this.G.g(i2, i3);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(gl.M(4.0f));
            this.G.setOnClickListener(new ub1((Object) this, (Object) X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            i0();
        }
        hcc hccVar = new hcc(this, new t82(this, (byte) 10), new qt2(this, b), null);
        this.X = hccVar;
        hccVar.u1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new dj1(this, frameLayout, b3));
        frameLayout.addView(this.X, que.e(-1, -1, ep7.D1));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.g3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        yo5 yo5Var = this.Q;
        if (yo5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            vl5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof cv1) {
                    cv1 cv1Var = (cv1) eVar;
                    e eVar2 = lastFragment;
                    if (cv1Var.a() == this.I && cv1Var.g4 == 0) {
                        cv1Var.rb(false, null);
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
            this.e.n(io5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                g0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                eaa.B(this.currentAccount);
                tL_messageService.random_id = eaa.D();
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
                y57 y57Var = new y57(this.currentAccount, tL_messageService, false, false);
                this.a0 = y57Var;
                arrayList2.add(y57Var);
                new ArrayList().add(tL_messageService);
                ce7.s1(this.currentAccount).z5(0, this.I, arrayList2);
                getMessagesController().n4.put(tL_messageService.local_id, yo5Var);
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
                getMessagesStorage().n1(arrayList3, null, false, true);
                getNotificationCenter().k(ep7.c0, new Object[0]);
                ep7 notificationCenter = getNotificationCenter();
                int i2 = ce7.s5;
                notificationCenter.k(2, 2);
            }
            f0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            g0(false, true);
        }
        i0();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ld7 ld7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ce7.s5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            h0();
            return;
        }
        if (i == ep7.g3 && (ld7Var = (ld7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(ld7Var.b);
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
                i0();
            }
        }
    }

    public final void e0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation == null && inputFile == null) || tLObject == null) {
                return;
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            TLRPC.UserFull Y1 = ce7.s1(this.currentAccount).Y1(this.I);
            if (Y1 != null) {
                Y1.personal_photo = tL_photos_photo.photo;
                Y1.flags |= TLObject.FLAG_21;
                getMessagesStorage().l2(Y1, true);
            }
            if (X1 != null) {
                TLRPC.PhotoSize x = tc4.x(arrayList, 100, false, null, false);
                TLRPC.PhotoSize x2 = tc4.x(arrayList, 1000, false, null, false);
                if (x != null && fileLocation != null) {
                    tc4.H(this.currentAccount);
                    File K = tc4.K(x, null, true, true);
                    tc4.H(this.currentAccount);
                    tc4.K(fileLocation, null, true, true).renameTo(K);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String l = ck9.l(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(x.location.volume_id);
                    sb2.append("_");
                    ho5.z().O(l, ck9.l(sb2, x.location.local_id, "@50_50"), io5.l(this.currentAccount, 1, X1));
                }
                if (x2 != null && fileLocation2 != null) {
                    tc4.H(this.currentAccount);
                    File K2 = tc4.K(x2, null, true, true);
                    tc4.H(this.currentAccount);
                    tc4.K(fileLocation2, null, true, true).renameTo(K2);
                }
                tb8.a(tL_photos_photo.photo, X1, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(X1);
                getMessagesStorage().n1(arrayList2, null, false, true);
                getMessagesController().U0(this.I);
                getNotificationCenter().k(ep7.c0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        e31.b0(this).V(arrayList2, gl.T2(sc6.a0("UserCustomPhotoSeted", null, 2131743390, X1.first_name)), null, null).j();
                    } else {
                        e31.b0(this).V(arrayList2, gl.T2(sc6.a0("UserCustomPhotoSeted", null, 2131743390, X1.first_name)), null, null).j();
                    }
                }
            }
            this.R = null;
            i0();
        }
    }

    @Override // xo5
    public final boolean f() {
        return this.T != 1;
    }

    public final void f0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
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
        getConnectionsManager().sendRequest(tL_photos_uploadContactProfilePhoto, new RequestDelegate() { // from class: du2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                gl.d3(new fu2(lu2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    public final void g0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<b81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<b81, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new y7((byte) 24, (Object) this, z));
        this.x.start();
    }

    @Override // xo5
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override // xo5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final l99 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0() {
        TLRPC.User X1;
        if (this.f == null || (X1 = getMessagesController().X1(Long.valueOf(this.I))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(Z());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(sc6.M0(2131748156, null));
        } else {
            textView.setText(d98.f().e("+" + Z()));
        }
        this.h.setText(sc6.d0(this.currentAccount, X1, null, null));
        if (this.R == null) {
            de0 de0Var = this.e;
            rb0 rb0Var = new rb0(0, X1);
            this.n = rb0Var;
            de0Var.g(X1, rb0Var);
        }
    }

    public final void i0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(io5.i(tc4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        rb0 rb0Var = this.n;
        if (rb0Var == null) {
            rb0Var = new rb0(0, X1);
            this.n = rb0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        de0 de0Var = this.e;
        if (fileLocation == null) {
            de0Var.g(X1, rb0Var);
        } else {
            de0Var.n(io5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ep7.g3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        this.L = ce7.s1(this.currentAccount).X3.getBoolean("dialog_bar_exception" + this.I, false);
        TLRPC.User X1 = this.I != 0 ? getMessagesController().X1(Long.valueOf(this.I)) : null;
        yo5 yo5Var = this.Q;
        if (yo5Var != null) {
            yo5Var.a = this;
            yo5Var.b = this;
        }
        this.H = ce7.s1(this.currentAccount).U0(this.I);
        return X1 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.g3);
        yo5 yo5Var = this.Q;
        if (yo5Var != null) {
            yo5Var.c();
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
        h0();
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
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // xo5
    public final boolean x() {
        return false;
    }

    public lu2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new yo5(0, true, true);
    }
}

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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tw2 extends e implements qv7, ku5 {
    public avb E;
    public rw2 F;
    public avb G;
    public wi7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public sw2 P;
    public final lu5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public mf0 V;
    public FrameLayout W;
    public akc X;
    public boolean Y;
    public boolean Z;
    public hva a;
    public db7 a0;
    public ax3 b;
    public ax3 c;
    public ax3 d;
    public mf0 e;
    public TextView f;
    public TextView h;
    public ad0 n;
    public final cyb r;
    public RadialProgressView s;
    public n91 w;
    public AnimatorSet x;
    public avb y;

    public tw2(Bundle bundle, cyb cybVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = cybVar;
        this.Q = new lu5(0, true, true);
    }

    @Override // ku5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ku5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override // ku5
    public final void U() {
        bm.f3(new gw2(this, (byte) 0));
    }

    @Override // ku5
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.f3(new Runnable() { // from class: hw2
            @Override // java.lang.Runnable
            public final void run() {
                tw2.this.g0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.f6));
        hashSet.add(Integer.valueOf(gyb.e6));
        hashSet.add(Integer.valueOf(gyb.B6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
    }

    public final String c0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        return (X1 == null || TextUtils.isEmpty(X1.phone)) ? this.M : X1.phone;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.J;
        eva evaVar = this.simpleActionBar;
        if (z) {
            evaVar.setTitle(ki6.M0(2131747994, null));
        } else {
            evaVar.setTitle(ki6.M0(2131751241, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw2(this));
        this.a = this.simpleActionBar.C(1, ki6.M0(this.J ? 2131751712 : 2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i = gyb.X5;
        cyb cybVar = this.r;
        izb.h(i, cybVar, frameLayout2);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(32.0f));
        this.W.addView(this.e, l3f.d(64, 64.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        n91 n91Var = new n91(this, context, paint, (byte) 5);
        this.w = n91Var;
        this.W.addView(n91Var, l3f.d(64, 64.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b2 = 0;
        this.s.setNoProgress(false);
        this.W.addView(this.s, l3f.d(64, 64.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        j0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        izb.X(textView, gyb.A6, cybVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(ki6.a0 ? 5 : 3);
        this.f.setTypeface(bm.o());
        FrameLayout frameLayout3 = this.W;
        TextView textView3 = this.f;
        boolean z2 = ki6.a0;
        TextView l = ft8.l(frameLayout3, textView3, l3f.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = l;
        izb.X(l, gyb.u6, cybVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(ki6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.W;
        TextView textView4 = this.h;
        boolean z3 = ki6.a0;
        frameLayout4.addView(textView4, l3f.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        ax3 ax3Var = new ax3(context, ki6.M0(2131750648, null), false, false, -1, this.r);
        this.b = ax3Var;
        ax3Var.d.setImeOptions(5);
        izb.h(i, cybVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: lw2
            public final /* synthetic */ tw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b2;
                tw2 tw2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            tw2Var.c.d.requestFocus();
                            zw3 zw3Var = tw2Var.c.d;
                            zw3Var.setSelection(zw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            tw2Var.a.performClick();
                        } else if (i2 == 5) {
                            tw2Var.d.d.requestFocus();
                            tw2Var.d.d.setSelection(tw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            tw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new qw2());
        this.b.setText(this.N);
        ax3 ax3Var2 = new ax3(context, ki6.M0(2131748750, null), false, false, -1, this.r);
        this.c = ax3Var2;
        ax3Var2.d.setImeOptions(5);
        izb.h(i, cybVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: lw2
            public final /* synthetic */ tw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                tw2 tw2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            tw2Var.c.d.requestFocus();
                            zw3 zw3Var = tw2Var.c.d;
                            zw3Var.setSelection(zw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            tw2Var.a.performClick();
                        } else if (i2 == 5) {
                            tw2Var.d.d.requestFocus();
                            tw2Var.d.d.setSelection(tw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            tw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.O);
        ax3 ax3Var3 = new ax3(context, ki6.M0(2131754388, null), true, true, getMessagesController().n4.G.f(), this.r);
        this.d = ax3Var3;
        izb.G(ax3Var3.d, gyb.Rc, cybVar);
        this.d.d.setImeOptions(6);
        izb.h(i, cybVar, this.d);
        final byte b3 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: lw2
            public final /* synthetic */ tw2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b32 = b3;
                tw2 tw2Var = this.b;
                switch (b32) {
                    case 0:
                        if (i2 == 5) {
                            tw2Var.c.d.requestFocus();
                            zw3 zw3Var = tw2Var.c.d;
                            zw3Var.setSelection(zw3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            tw2Var.a.performClick();
                        } else if (i2 == 5) {
                            tw2Var.d.d.requestFocus();
                            tw2Var.d.d.setSelection(tw2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            tw2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            avb avbVar = new avb(context, cybVar);
            this.y = avbVar;
            avbVar.o(R.drawable.msg_addphoto, ki6.a0(null, null, 2131743954, X1.first_name), true);
            this.y.setBackground(gyb.J0(cybVar, true));
            avb avbVar2 = this.y;
            int i2 = gyb.p6;
            int i3 = gyb.o6;
            avbVar2.g(i2, i3);
            final gb9 gb9Var = new gb9(R.raw.photo_suggest_icon, bm.M(50.0f), bm.M(50.0f), false, null);
            this.y.e.setTranslationX(-bm.M(8.0f));
            this.y.e.setAnimation(gb9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: nw2
                public final /* synthetic */ tw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    final gb9 gb9Var2 = gb9Var;
                    TLRPC.User user = X1;
                    final tw2 tw2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            tw2Var.S = (byte) 1;
                            lu5 lu5Var = tw2Var.Q;
                            lu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            lu5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: jw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    gb9 gb9Var3 = gb9Var2;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            gb9Var2.I(0);
                            gb9Var2.L(43);
                            tw2Var.y.e.d();
                            break;
                        default:
                            tw2Var.S = (byte) 2;
                            lu5 lu5Var2 = tw2Var.Q;
                            lu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            lu5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: jw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    gb9 gb9Var3 = gb9Var2;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            gb9Var2.I(0);
                            gb9Var2.L(43);
                            tw2Var.E.e.d();
                            break;
                    }
                }
            });
            avb avbVar3 = new avb(context, cybVar);
            this.E = avbVar3;
            avbVar3.o(R.drawable.msg_addphoto, ki6.a0(null, null, 2131743237, X1.first_name), false);
            this.E.setBackground(gyb.J0(cybVar, true));
            this.E.g(i2, i3);
            final gb9 gb9Var2 = new gb9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
            this.E.e.setTranslationX(-bm.M(8.0f));
            this.E.e.setAnimation(gb9Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) { // from class: nw2
                public final /* synthetic */ tw2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    final gb9 gb9Var22 = gb9Var2;
                    TLRPC.User user = X1;
                    final tw2 tw2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            tw2Var.S = (byte) 1;
                            lu5 lu5Var = tw2Var.Q;
                            lu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            lu5Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: jw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    gb9 gb9Var3 = gb9Var22;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            gb9Var22.I(0);
                            gb9Var22.L(43);
                            tw2Var.y.e.d();
                            break;
                        default:
                            tw2Var.S = (byte) 2;
                            lu5 lu5Var2 = tw2Var.Q;
                            lu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            lu5Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new vc((byte) 10), new DialogInterface.OnDismissListener() { // from class: jw2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    gb9 gb9Var3 = gb9Var22;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                break;
                                            } else {
                                                gb9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            gb9Var22.I(0);
                            gb9Var22.L(43);
                            tw2Var.E.e.d();
                            break;
                    }
                }
            });
            this.V = new mf0(context);
            this.F = new rw2(this, context, cybVar);
            ad0 ad0Var = this.n;
            if (ad0Var == null) {
                ad0Var = new ad0(0, X1);
                this.n = ad0Var;
            }
            this.V.g(X1.photo, ad0Var);
            this.F.addView(this.V, l3f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(ki6.M0(2131745727, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(gyb.J0(cybVar, true));
            this.F.g(i2, i3);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            avb avbVar4 = new avb(context, cybVar);
            this.G = avbVar4;
            avbVar4.o(R.drawable.menu_birthday, ki6.a0(null, null, 2131743236, new Object[0]), false);
            this.G.setBackground(gyb.J0(cybVar, true));
            this.G.g(i2, i3);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(bm.M(4.0f));
            this.G.setOnClickListener(new fd1((Object) this, (Object) X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            l0();
        }
        akc akcVar = new akc(this, new la2(this, (byte) 10), new ow2(this, b2), null);
        this.X = akcVar;
        akcVar.y1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new ok1(this, frameLayout, b3));
        frameLayout.addView(this.X, l3f.e(-1, -1, uv7.D1));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.h3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final /* synthetic */ void d0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new tf(this, (byte) 15));
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wi7 wi7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = oj7.w5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            k0();
            return;
        }
        if (i == uv7.h3 && (wi7Var = (wi7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(wi7Var.b);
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
                l0();
            }
        }
    }

    @Override // ku5
    public final boolean e() {
        return this.T != 1;
    }

    public final void e0(TLRPC.User user) {
        this.R = null;
        i0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = oj7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().p2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = xf4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(arrayList, 1000, false, null, false);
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
        getMessagesStorage().q1(arrayList2, null, false, true);
        l0();
        getNotificationCenter().k(uv7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void f0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.f1()));
            uv7.f(this.currentAccount).k(uv7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void g0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        lu5 lu5Var = this.Q;
        if (lu5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            ir5 parentLayout = getParentLayout();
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
                        gw1Var.pb(false, null);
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
            this.e.n(vt5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                j0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tga.B(this.currentAccount);
                tL_messageService.random_id = tga.D();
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
                db7 db7Var = new db7(this.currentAccount, tL_messageService, false, false);
                this.a0 = db7Var;
                arrayList2.add(db7Var);
                new ArrayList().add(tL_messageService);
                oj7.s1(this.currentAccount).A5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, lu5Var);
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
                getMessagesStorage().q1(arrayList3, null, false, true);
                getNotificationCenter().k(uv7.e0, new Object[0]);
                uv7 notificationCenter = getNotificationCenter();
                int i2 = oj7.w5;
                notificationCenter.k(2, 2);
            }
            i0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            j0(false, true);
        }
        l0();
    }

    @Override // ku5
    public final bm8 getCloseIntoObject() {
        return null;
    }

    @Override // ku5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final cyb getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation == null && inputFile == null) || tLObject == null) {
                return;
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            TLRPC.UserFull Y1 = oj7.s1(this.currentAccount).Y1(this.I);
            if (Y1 != null) {
                Y1.personal_photo = tL_photos_photo.photo;
                Y1.flags |= TLObject.FLAG_21;
                getMessagesStorage().p2(Y1, true);
            }
            if (X1 != null) {
                TLRPC.PhotoSize x = xf4.x(arrayList, 100, false, null, false);
                TLRPC.PhotoSize x2 = xf4.x(arrayList, 1000, false, null, false);
                if (x != null && fileLocation != null) {
                    xf4.H(this.currentAccount);
                    File L = xf4.L(x, null, true, true);
                    xf4.H(this.currentAccount);
                    xf4.L(fileLocation, null, true, true).renameTo(L);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String k = ss9.k(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(x.location.volume_id);
                    sb2.append("_");
                    ut5.z().P(k, ss9.k(sb2, x.location.local_id, "@50_50"), vt5.l(this.currentAccount, 1, X1));
                }
                if (x2 != null && fileLocation2 != null) {
                    xf4.H(this.currentAccount);
                    File L2 = xf4.L(x2, null, true, true);
                    xf4.H(this.currentAccount);
                    xf4.L(fileLocation2, null, true, true).renameTo(L2);
                }
                mi8.a(tL_photos_photo.photo, X1, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(X1);
                getMessagesStorage().q1(arrayList2, null, false, true);
                getMessagesController().U0(this.I);
                getNotificationCenter().k(uv7.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        m41.b0(this).V(arrayList2, bm.V2(ki6.a0("UserCustomPhotoSeted", null, 2131743301, X1.first_name)), null, null).j();
                    } else {
                        m41.b0(this).V(arrayList2, bm.V2(ki6.a0("UserCustomPhotoSeted", null, 2131743301, X1.first_name)), null, null).j();
                    }
                }
            }
            this.R = null;
            l0();
        }
    }

    public final void i0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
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
        getConnectionsManager().sendRequest(tL_photos_uploadContactProfilePhoto, new RequestDelegate() { // from class: kw2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.f3(new mw2(tw2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<n91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<n91, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new a8((byte) 24, (Object) this, z));
        this.x.start();
    }

    public final void k0() {
        TLRPC.User X1;
        if (this.f == null || (X1 = getMessagesController().X1(Long.valueOf(this.I))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(c0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(ki6.M0(2131748121, null));
        } else {
            textView.setText(yf8.g().f("+" + c0()));
        }
        this.h.setText(ki6.d0(this.currentAccount, X1, null, null));
        if (this.R == null) {
            mf0 mf0Var = this.e;
            ad0 ad0Var = new ad0(0, X1);
            this.n = ad0Var;
            mf0Var.g(X1, ad0Var);
        }
    }

    public final void l0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(vt5.i(xf4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        ad0 ad0Var = this.n;
        if (ad0Var == null) {
            ad0Var = new ad0(0, X1);
            this.n = ad0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        mf0 mf0Var = this.e;
        if (fileLocation == null) {
            mf0Var.g(X1, ad0Var);
        } else {
            mf0Var.n(vt5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, uv7.h3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        this.L = oj7.s1(this.currentAccount).Z3.getBoolean("dialog_bar_exception" + this.I, false);
        TLRPC.User X1 = this.I != 0 ? getMessagesController().X1(Long.valueOf(this.I)) : null;
        lu5 lu5Var = this.Q;
        if (lu5Var != null) {
            lu5Var.a = this;
            lu5Var.b = this;
        }
        this.H = oj7.s1(this.currentAccount).U0(this.I);
        return X1 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, uv7.h3);
        lu5 lu5Var = this.Q;
        if (lu5Var != null) {
            lu5Var.c();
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
        k0();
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
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ku5
    public final boolean y() {
        return false;
    }

    public tw2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new lu5(0, true, true);
    }
}

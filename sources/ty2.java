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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ty2 extends e implements a38, d06 {
    public hod H;
    public ry2 I;
    public hod J;
    public tp7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public sy2 S;
    public final e06 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public vg0 Y;
    public FrameLayout Z;
    public q4b a;
    public cee a0;
    public q04 b;
    public boolean b0;
    public q04 c;
    public boolean c0;
    public q04 d;
    public vh7 d0;
    public vg0 e;
    public TextView f;
    public TextView h;
    public je0 n;
    public final krd r;
    public RadialProgressView s;
    public ya1 w;
    public AnimatorSet x;
    public hod y;

    public ty2(Bundle bundle, krd krdVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = krdVar;
        this.T = new e06(0, true, true);
    }

    @Override // d06
    public final boolean A() {
        return false;
    }

    @Override // d06
    public final void L(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // d06
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.W = this.V;
        radialProgressView.setProgress(0.0f);
    }

    @Override // d06
    public final void a0() {
        an.h3(new hy2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.f6));
        hashSet.add(Integer.valueOf(ord.e6));
        hashSet.add(Integer.valueOf(ord.B6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
    }

    @Override // d06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        an.h3(new Runnable() { // from class: iy2
            @Override // java.lang.Runnable
            public final void run() {
                ty2.this.n0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.M;
        n4b n4bVar = this.simpleActionBar;
        if (z) {
            n4bVar.setTitle(qo6.M0(2131747917, null));
        } else {
            n4bVar.setTitle(qo6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new py2(this));
        this.a = this.simpleActionBar.D(1, qo6.M0(this.M ? 2131751676 : 2131745508, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i = ord.X5;
        krd krdVar = this.r;
        qsd.h(i, krdVar, frameLayout2);
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(32.0f));
        this.Z.addView(this.e, tzg.d(64, 64.0f, (qo6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        ya1 ya1Var = new ya1(this, context, paint, (byte) 5);
        this.w = ya1Var;
        this.Z.addView(ya1Var, tzg.d(64, 64.0f, (qo6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(an.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b2 = 0;
        this.s.setNoProgress(false);
        this.Z.addView(this.s, tzg.d(64, 64.0f, (qo6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        q0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        qsd.X(textView, ord.A6, krdVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(qo6.a0 ? 5 : 3);
        this.f.setTypeface(an.o());
        FrameLayout frameLayout3 = this.Z;
        TextView textView3 = this.f;
        boolean z2 = qo6.a0;
        TextView m = g19.m(frameLayout3, textView3, tzg.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = m;
        qsd.X(m, ord.u6, krdVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(qo6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.Z;
        TextView textView4 = this.h;
        boolean z3 = qo6.a0;
        frameLayout4.addView(textView4, tzg.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        q04 q04Var = new q04(context, qo6.M0(2131750612, null), false, false, -1, this.r);
        this.b = q04Var;
        q04Var.d.setImeOptions(5);
        qsd.h(i, krdVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: my2
            public final /* synthetic */ ty2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b2;
                ty2 ty2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            ty2Var.c.d.requestFocus();
                            p04 p04Var = ty2Var.c.d;
                            p04Var.setSelection(p04Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            ty2Var.a.performClick();
                        } else if (i2 == 5) {
                            ty2Var.d.d.requestFocus();
                            ty2Var.d.d.setSelection(ty2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            ty2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new qy2());
        this.b.setText(this.Q);
        q04 q04Var2 = new q04(context, qo6.M0(2131748671, null), false, false, -1, this.r);
        this.c = q04Var2;
        q04Var2.d.setImeOptions(5);
        qsd.h(i, krdVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: my2
            public final /* synthetic */ ty2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                ty2 ty2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            ty2Var.c.d.requestFocus();
                            p04 p04Var = ty2Var.c.d;
                            p04Var.setSelection(p04Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            ty2Var.a.performClick();
                        } else if (i2 == 5) {
                            ty2Var.d.d.requestFocus();
                            ty2Var.d.d.setSelection(ty2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            ty2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.R);
        q04 q04Var3 = new q04(context, qo6.M0(2131754388, null), true, true, getMessagesController().r4.L.f(), this.r);
        this.d = q04Var3;
        qsd.G(q04Var3.d, ord.Rc, krdVar);
        this.d.d.setImeOptions(6);
        qsd.h(i, krdVar, this.d);
        final byte b3 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: my2
            public final /* synthetic */ ty2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b32 = b3;
                ty2 ty2Var = this.b;
                switch (b32) {
                    case 0:
                        if (i2 == 5) {
                            ty2Var.c.d.requestFocus();
                            p04 p04Var = ty2Var.c.d;
                            p04Var.setSelection(p04Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            ty2Var.a.performClick();
                        } else if (i2 == 5) {
                            ty2Var.d.d.requestFocus();
                            ty2Var.d.d.setSelection(ty2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            ty2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.M) {
            final TLRPC.User b22 = getMessagesController().b2(Long.valueOf(this.L));
            hod hodVar = new hod(context, krdVar);
            this.y = hodVar;
            hodVar.o(R.drawable.msg_addphoto, qo6.a0(null, null, 2131743847, b22.first_name), true);
            this.y.setBackground(ord.K0(krdVar, true));
            hod hodVar2 = this.y;
            int i2 = ord.p6;
            int i3 = ord.o6;
            hodVar2.g(i2, i3);
            final qj9 qj9Var = new qj9(R.raw.photo_suggest_icon, an.M(50.0f), an.M(50.0f), false, null);
            this.y.e.setTranslationX(-an.M(8.0f));
            this.y.e.setAnimation(qj9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: oy2
                public final /* synthetic */ ty2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    final qj9 qj9Var2 = qj9Var;
                    TLRPC.User user = b22;
                    final ty2 ty2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            ty2Var.V = (byte) 1;
                            e06 e06Var = ty2Var.T;
                            e06Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            e06Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: ky2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    qj9 qj9Var3 = qj9Var2;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            qj9Var2.I(0);
                            qj9Var2.L(43);
                            ty2Var.y.e.d();
                            break;
                        default:
                            ty2Var.V = (byte) 2;
                            e06 e06Var2 = ty2Var.T;
                            e06Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            e06Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: ky2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    qj9 qj9Var3 = qj9Var2;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            qj9Var2.I(0);
                            qj9Var2.L(43);
                            ty2Var.H.e.d();
                            break;
                    }
                }
            });
            hod hodVar3 = new hod(context, krdVar);
            this.H = hodVar3;
            hodVar3.o(R.drawable.msg_addphoto, qo6.a0(null, null, 2131743128, b22.first_name), false);
            this.H.setBackground(ord.K0(krdVar, true));
            this.H.g(i2, i3);
            final qj9 qj9Var2 = new qj9(R.raw.camera_outline, an.M(50.0f), an.M(50.0f), false, null);
            this.H.e.setTranslationX(-an.M(8.0f));
            this.H.e.setAnimation(qj9Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: oy2
                public final /* synthetic */ ty2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    final qj9 qj9Var22 = qj9Var2;
                    TLRPC.User user = b22;
                    final ty2 ty2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            ty2Var.V = (byte) 1;
                            e06 e06Var = ty2Var.T;
                            e06Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            e06Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: ky2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    qj9 qj9Var3 = qj9Var22;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            qj9Var22.I(0);
                            qj9Var22.L(43);
                            ty2Var.y.e.d();
                            break;
                        default:
                            ty2Var.V = (byte) 2;
                            e06 e06Var2 = ty2Var.T;
                            e06Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            e06Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: ky2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    qj9 qj9Var3 = qj9Var22;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                break;
                                            } else {
                                                qj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            qj9Var22.I(0);
                            qj9Var22.L(43);
                            ty2Var.H.e.d();
                            break;
                    }
                }
            });
            this.Y = new vg0(context);
            this.I = new ry2(this, context, krdVar);
            je0 je0Var = this.n;
            if (je0Var == null) {
                je0Var = new je0(0, b22);
                this.n = je0Var;
            }
            this.Y.g(b22.photo, je0Var);
            this.I.addView(this.Y, tzg.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(qo6.M0(2131745649, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(ord.K0(krdVar, true));
            this.I.g(i2, i3);
            this.I.setOnClickListener(new b0(this, context, b22, (byte) 26));
            hod hodVar4 = new hod(context, krdVar);
            this.J = hodVar4;
            hodVar4.o(R.drawable.menu_birthday, qo6.a0(null, null, 2131743127, new Object[0]), false);
            this.J.setBackground(ord.K0(krdVar, true));
            this.J.g(i2, i3);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(an.M(4.0f));
            this.J.setOnClickListener(new pe1((Object) this, (Object) b22, (byte) 24));
            TLRPC.UserFull c2 = getMessagesController().c2(this.L);
            if (c2 != null) {
                TLRPC.Photo photo = c2.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = c2.fallback_photo;
                }
            }
            s0();
        }
        cee ceeVar = new cee(this, new hc2(this, (byte) 10), new oq2(this, b3), null);
        this.a0 = ceeVar;
        ceeVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new cm1(this, frameLayout, b3));
        frameLayout.addView(this.a0, tzg.e(-1, -1, e38.D1));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tp7 tp7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kq7.A5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            r0();
            return;
        }
        if (i == e38.k3 && (tp7Var = (tp7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(tp7Var.b);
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

    @Override // d06
    public final boolean g() {
        return this.W != 1;
    }

    @Override // d06
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override // d06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final krd getResourceProvider() {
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
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        return (b2 == null || TextUtils.isEmpty(b2.phone)) ? this.P : b2.phone;
    }

    public final void k0(TL_account.TL_birthday tL_birthday) {
        vjd vjdVar = new vjd();
        vjdVar.id = getMessagesController().s1(this.L);
        vjdVar.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(vjdVar, new sg(this, (byte) 15));
    }

    public final void l0(TLRPC.User user) {
        this.U = null;
        p0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        b2.photo.personal = false;
        TLRPC.UserFull c2 = kq7.w1(this.currentAccount).c2(this.L);
        if (c2 != null) {
            c2.personal_photo = null;
            c2.flags &= -2097153;
            getMessagesStorage().q2(c2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            b2.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = hk4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(arrayList, 1000, false, null, false);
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
        arrayList2.add(user);
        getMessagesStorage().r1(arrayList2, null, false, true);
        s0();
        getNotificationCenter().k(e38.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void m0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.i1()));
            e38.f(this.currentAccount).k(e38.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void n0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        e06 e06Var = this.T;
        if (e06Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            yw5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof rx1) {
                    rx1 rx1Var = (rx1) eVar;
                    e eVar2 = lastFragment;
                    if (rx1Var.a() == this.L && rx1Var.k4 == 0) {
                        rx1Var.Db(false, null);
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
            this.e.m(oz5.e(this.U), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
            if (this.W == 2) {
                q0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                wpa.B(this.currentAccount);
                tL_messageService.random_id = wpa.D();
                tL_messageService.dialog_id = this.L;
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
                tL_peerUser2.user_id = this.L;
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
                vh7 vh7Var = new vh7(this.currentAccount, tL_messageService, false, false);
                this.d0 = vh7Var;
                arrayList2.add(vh7Var);
                new ArrayList().add(tL_messageService);
                kq7.w1(this.currentAccount).G5(0, this.L, arrayList2);
                getMessagesController().t4.put(tL_messageService.local_id, e06Var);
            }
        } else {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
            if (this.d0 == null && b2 != null) {
                boolean z2 = inputFile2 != null;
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
                getNotificationCenter().k(e38.e0, new Object[0]);
                e38 notificationCenter = getNotificationCenter();
                int i2 = kq7.A5;
                notificationCenter.k(2, 2);
            }
            p0(this.U, photoSize2.location, inputFile, inputFile2, videoSize, d, this.W);
            q0(false, true);
        }
        s0();
    }

    public final void o0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation == null && inputFile == null) || tLObject == null) {
                return;
            }
            lpc lpcVar = (lpc) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
            TLRPC.UserFull c2 = kq7.w1(this.currentAccount).c2(this.L);
            if (c2 != null) {
                c2.personal_photo = lpcVar.photo;
                c2.flags |= TLObject.FLAG_21;
                getMessagesStorage().q2(c2, true);
            }
            if (b2 != null) {
                TLRPC.PhotoSize y = hk4.y(arrayList, 100, false, null, false);
                TLRPC.PhotoSize y2 = hk4.y(arrayList, 1000, false, null, false);
                if (y != null && fileLocation != null) {
                    hk4.I(this.currentAccount);
                    File M = hk4.M(y, null, true, true);
                    hk4.I(this.currentAccount);
                    hk4.M(fileLocation, null, true, true).renameTo(M);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String j = ayb.j(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(y.location.volume_id);
                    sb2.append("_");
                    nz5.z().P(j, ayb.j(sb2, y.location.local_id, "@50_50"), oz5.l(this.currentAccount, 1, b2));
                }
                if (y2 != null && fileLocation2 != null) {
                    hk4.I(this.currentAccount);
                    File M2 = hk4.M(y2, null, true, true);
                    hk4.I(this.currentAccount);
                    hk4.M(fileLocation2, null, true, true).renameTo(M2);
                }
                lq8.a(lpcVar.photo, b2, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(b2);
                getMessagesStorage().r1(arrayList2, null, false, true);
                getMessagesController().W0(this.L);
                getNotificationCenter().k(e38.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        x51.b0(this).V(arrayList2, an.X2(qo6.a0("UserCustomPhotoSeted", null, 2131743192, b2.first_name)), null, null).j();
                    } else {
                        x51.b0(this).V(arrayList2, an.X2(qo6.a0("UserCustomPhotoSeted", null, 2131743192, b2.first_name)), null, null).j();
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
        getNotificationCenter().b(this, e38.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        this.O = kq7.w1(this.currentAccount).c4.getBoolean("dialog_bar_exception" + this.L, false);
        TLRPC.User b2 = this.L != 0 ? getMessagesController().b2(Long.valueOf(this.L)) : null;
        e06 e06Var = this.T;
        if (e06Var != null) {
            e06Var.a = this;
            e06Var.b = this;
        }
        this.K = kq7.w1(this.currentAccount).W0(this.L);
        return b2 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.k3);
        e06 e06Var = this.T;
        if (e06Var != null) {
            e06Var.c();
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
        TLRPC.User b2;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
                return;
            }
            this.n.q(b2);
            this.e.invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        fhd fhdVar = new fhd();
        fhdVar.user_id = getMessagesController().s1(this.L);
        if (inputFile != null) {
            fhdVar.file = inputFile;
            fhdVar.flags |= 1;
        }
        if (inputFile2 != null) {
            fhdVar.video = inputFile2;
            int i2 = fhdVar.flags;
            fhdVar.video_start_ts = d;
            fhdVar.flags = i2 | 6;
        }
        if (videoSize != null) {
            fhdVar.flags |= 32;
            fhdVar.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            fhdVar.suggest = true;
            fhdVar.flags |= 8;
        } else {
            fhdVar.save = true;
            fhdVar.flags |= 16;
        }
        getConnectionsManager().sendRequest(fhdVar, new RequestDelegate() { // from class: ly2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new ny2(ty2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<ya1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<ya1, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new a8((byte) 23, (Object) this, z));
        this.x.start();
    }

    public final void r0() {
        TLRPC.User b2;
        if (this.f == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(j0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(qo6.M0(2131748044, null));
        } else {
            textView.setText(wn8.g().f("+" + j0()));
        }
        this.h.setText(qo6.d0(this.currentAccount, b2, null, null));
        if (this.U == null) {
            vg0 vg0Var = this.e;
            je0 je0Var = new je0(0, b2);
            this.n = je0Var;
            vg0Var.g(b2, je0Var);
        }
    }

    public final void s0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.X) != null) {
            this.Y.m(oz5.i(hk4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        je0 je0Var = this.n;
        if (je0Var == null) {
            je0Var = new je0(0, b2);
            this.n = je0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        vg0 vg0Var = this.e;
        if (fileLocation == null) {
            vg0Var.g(b2, je0Var);
        } else {
            vg0Var.m(oz5.e(fileLocation), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ty2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new e06(0, true, true);
    }
}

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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bz2 extends e implements f38, l06 {
    public c5c H;
    public zy2 I;
    public c5c J;
    public yp7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public az2 S;
    public final m06 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public yg0 Y;
    public FrameLayout Z;
    public y4b a;
    public yuc a0;
    public v04 b;
    public boolean b0;
    public v04 c;
    public boolean c0;
    public v04 d;
    public fi7 d0;
    public yg0 e;
    public TextView f;
    public TextView h;
    public le0 n;
    public final h8c r;
    public RadialProgressView s;
    public eb1 w;
    public AnimatorSet x;
    public c5c y;

    public bz2(Bundle bundle, h8c h8cVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = h8cVar;
        this.T = new m06(0, true, true);
    }

    @Override // l06
    public final boolean C() {
        return false;
    }

    @Override // l06
    public final void M(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // l06
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.W = this.V;
        radialProgressView.setProgress(0.0f);
    }

    @Override // l06
    public final void a0() {
        cn.g3(new py2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.f6));
        hashSet.add(Integer.valueOf(l8c.e6));
        hashSet.add(Integer.valueOf(l8c.B6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
    }

    @Override // l06
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        cn.g3(new Runnable() { // from class: qy2
            @Override // java.lang.Runnable
            public final void run() {
                bz2.this.m0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.M;
        v4b v4bVar = this.simpleActionBar;
        if (z) {
            v4bVar.setTitle(xo6.M0(2131747914, null));
        } else {
            v4bVar.setTitle(xo6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new xy2(this));
        this.a = this.simpleActionBar.D(1, xo6.M0(this.M ? 2131751676 : 2131745505, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i = l8c.X5;
        h8c h8cVar = this.r;
        n9c.h(i, h8cVar, frameLayout2);
        yg0 yg0Var = new yg0(context);
        this.e = yg0Var;
        yg0Var.setRoundRadius(cn.M(32.0f));
        this.Z.addView(this.e, mgf.d(64, 64.0f, (xo6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        eb1 eb1Var = new eb1(this, context, paint, (byte) 5);
        this.w = eb1Var;
        this.Z.addView(eb1Var, mgf.d(64, 64.0f, (xo6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(cn.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b2 = 0;
        this.s.setNoProgress(false);
        this.Z.addView(this.s, mgf.d(64, 64.0f, (xo6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        p0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        n9c.X(textView, l8c.A6, h8cVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(xo6.a0 ? 5 : 3);
        this.f.setTypeface(cn.o());
        FrameLayout frameLayout3 = this.Z;
        TextView textView3 = this.f;
        boolean z2 = xo6.a0;
        TextView m = j19.m(frameLayout3, textView3, mgf.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = m;
        n9c.X(m, l8c.u6, h8cVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(xo6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.Z;
        TextView textView4 = this.h;
        boolean z3 = xo6.a0;
        frameLayout4.addView(textView4, mgf.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        v04 v04Var = new v04(context, xo6.M0(2131750612, null), false, false, -1, this.r);
        this.b = v04Var;
        v04Var.d.setImeOptions(5);
        n9c.h(i, h8cVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: uy2
            public final /* synthetic */ bz2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b2;
                bz2 bz2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            bz2Var.c.d.requestFocus();
                            u04 u04Var = bz2Var.c.d;
                            u04Var.setSelection(u04Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            bz2Var.a.performClick();
                        } else if (i2 == 5) {
                            bz2Var.d.d.requestFocus();
                            bz2Var.d.d.setSelection(bz2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            bz2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new yy2());
        this.b.setText(this.Q);
        v04 v04Var2 = new v04(context, xo6.M0(2131748668, null), false, false, -1, this.r);
        this.c = v04Var2;
        v04Var2.d.setImeOptions(5);
        n9c.h(i, h8cVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: uy2
            public final /* synthetic */ bz2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b3 = b;
                bz2 bz2Var = this.b;
                switch (b3) {
                    case 0:
                        if (i2 == 5) {
                            bz2Var.c.d.requestFocus();
                            u04 u04Var = bz2Var.c.d;
                            u04Var.setSelection(u04Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            bz2Var.a.performClick();
                        } else if (i2 == 5) {
                            bz2Var.d.d.requestFocus();
                            bz2Var.d.d.setSelection(bz2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            bz2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.R);
        v04 v04Var3 = new v04(context, xo6.M0(2131754388, null), true, true, getMessagesController().r4.L.f(), this.r);
        this.d = v04Var3;
        n9c.G(v04Var3.d, l8c.Rc, h8cVar);
        this.d.d.setImeOptions(6);
        n9c.h(i, h8cVar, this.d);
        final byte b3 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: uy2
            public final /* synthetic */ bz2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b32 = b3;
                bz2 bz2Var = this.b;
                switch (b32) {
                    case 0:
                        if (i2 == 5) {
                            bz2Var.c.d.requestFocus();
                            u04 u04Var = bz2Var.c.d;
                            u04Var.setSelection(u04Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            bz2Var.a.performClick();
                        } else if (i2 == 5) {
                            bz2Var.d.d.requestFocus();
                            bz2Var.d.d.setSelection(bz2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            bz2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.M) {
            final TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.L));
            c5c c5cVar = new c5c(context, h8cVar);
            this.y = c5cVar;
            c5cVar.o(R.drawable.msg_addphoto, xo6.a0(null, null, 2131743844, a2.first_name), true);
            this.y.setBackground(l8c.K0(h8cVar, true));
            c5c c5cVar2 = this.y;
            int i2 = l8c.p6;
            int i3 = l8c.o6;
            c5cVar2.g(i2, i3);
            final vj9 vj9Var = new vj9(R.raw.photo_suggest_icon, cn.M(50.0f), cn.M(50.0f), false, null);
            this.y.e.setTranslationX(-cn.M(8.0f));
            this.y.e.setAnimation(vj9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: wy2
                public final /* synthetic */ bz2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b2;
                    final vj9 vj9Var2 = vj9Var;
                    TLRPC.User user = a2;
                    final bz2 bz2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            bz2Var.V = (byte) 1;
                            m06 m06Var = bz2Var.T;
                            m06Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            m06Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sy2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    vj9 vj9Var3 = vj9Var2;
                                    bz2 bz2Var2 = bz2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(86);
                                                bz2Var2.H.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(85);
                                                bz2Var2.y.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            vj9Var2.I(0);
                            vj9Var2.L(43);
                            bz2Var.y.e.d();
                            break;
                        default:
                            bz2Var.V = (byte) 2;
                            m06 m06Var2 = bz2Var.T;
                            m06Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            m06Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sy2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    vj9 vj9Var3 = vj9Var2;
                                    bz2 bz2Var2 = bz2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(86);
                                                bz2Var2.H.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(85);
                                                bz2Var2.y.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            vj9Var2.I(0);
                            vj9Var2.L(43);
                            bz2Var.H.e.d();
                            break;
                    }
                }
            });
            c5c c5cVar3 = new c5c(context, h8cVar);
            this.H = c5cVar3;
            c5cVar3.o(R.drawable.msg_addphoto, xo6.a0(null, null, 2131743125, a2.first_name), false);
            this.H.setBackground(l8c.K0(h8cVar, true));
            this.H.g(i2, i3);
            final vj9 vj9Var2 = new vj9(R.raw.camera_outline, cn.M(50.0f), cn.M(50.0f), false, null);
            this.H.e.setTranslationX(-cn.M(8.0f));
            this.H.e.setAnimation(vj9Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: wy2
                public final /* synthetic */ bz2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b4 = b;
                    final vj9 vj9Var22 = vj9Var2;
                    TLRPC.User user = a2;
                    final bz2 bz2Var = this.b;
                    final byte b5 = 1;
                    final byte b6 = 0;
                    switch (b4) {
                        case 0:
                            bz2Var.V = (byte) 1;
                            m06 m06Var = bz2Var.T;
                            m06Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            m06Var.n((userProfilePhoto != null ? userProfilePhoto.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sy2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b5;
                                    vj9 vj9Var3 = vj9Var22;
                                    bz2 bz2Var2 = bz2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(86);
                                                bz2Var2.H.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(85);
                                                bz2Var2.y.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            vj9Var22.I(0);
                            vj9Var22.L(43);
                            bz2Var.y.e.d();
                            break;
                        default:
                            bz2Var.V = (byte) 2;
                            m06 m06Var2 = bz2Var.T;
                            m06Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            m06Var2.n((userProfilePhoto2 != null ? userProfilePhoto2.photo_small : null) != null, new wd((byte) 10), new DialogInterface.OnDismissListener() { // from class: sy2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b7 = b6;
                                    vj9 vj9Var3 = vj9Var22;
                                    bz2 bz2Var2 = bz2Var;
                                    switch (b7) {
                                        case 0:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(86);
                                                bz2Var2.H.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!bz2Var2.T.g()) {
                                                vj9Var3.L(85);
                                                bz2Var2.y.e.d();
                                                break;
                                            } else {
                                                vj9Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            vj9Var22.I(0);
                            vj9Var22.L(43);
                            bz2Var.H.e.d();
                            break;
                    }
                }
            });
            this.Y = new yg0(context);
            this.I = new zy2(this, context, h8cVar);
            le0 le0Var = this.n;
            if (le0Var == null) {
                le0Var = new le0(0, a2);
                this.n = le0Var;
            }
            this.Y.g(a2.photo, le0Var);
            this.I.addView(this.Y, mgf.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(xo6.M0(2131745646, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(l8c.K0(h8cVar, true));
            this.I.g(i2, i3);
            this.I.setOnClickListener(new b0(this, context, a2, (byte) 26));
            c5c c5cVar4 = new c5c(context, h8cVar);
            this.J = c5cVar4;
            c5cVar4.o(R.drawable.menu_birthday, xo6.a0(null, null, 2131743124, new Object[0]), false);
            this.J.setBackground(l8c.K0(h8cVar, true));
            this.J.g(i2, i3);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(cn.M(4.0f));
            this.J.setOnClickListener(new ve1((Object) this, (Object) a2, (byte) 24));
            TLRPC.UserFull b22 = getMessagesController().b2(this.L);
            if (b22 != null) {
                TLRPC.Photo photo = b22.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = b22.fallback_photo;
                }
            }
            r0();
        }
        yuc yucVar = new yuc(this, new pc2(this, (byte) 10), new wq2(this, b3), null);
        this.a0 = yucVar;
        yucVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new im1(this, frameLayout, b3));
        frameLayout.addView(this.a0, mgf.e(-1, -1, j38.D1));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yp7 yp7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pq7.A5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            q0();
            return;
        }
        if (i == j38.k3 && (yp7Var = (yp7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(yp7Var.b);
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
                r0();
            }
        }
    }

    @Override // l06
    public final boolean f() {
        return this.W != 1;
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8c getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final String i0() {
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.L));
        return (a2 == null || TextUtils.isEmpty(a2.phone)) ? this.P : a2.phone;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0(TL_account.TL_birthday tL_birthday) {
        TLMethod_users_suggestBirthday tLMethod_users_suggestBirthday = new TLMethod_users_suggestBirthday();
        tLMethod_users_suggestBirthday.id = getMessagesController().r1(this.L);
        tLMethod_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_suggestBirthday, new ug(this, (byte) 15));
    }

    public final void k0(TLRPC.User user) {
        this.U = null;
        o0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.L));
        a2.photo.personal = false;
        TLRPC.UserFull b2 = pq7.v1(this.currentAccount).b2(this.L);
        if (b2 != null) {
            b2.personal_photo = null;
            b2.flags &= -2097153;
            getMessagesStorage().p2(b2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            a2.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = ok4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(arrayList, 1000, false, null, false);
            if (y != null) {
                a2.photo.photo_small = y.location;
            }
            if (y2 != null) {
                a2.photo.photo_big = y2.location;
            }
        } else {
            a2.photo = null;
            a2.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().q1(arrayList2, null, false, true);
        r0();
        getNotificationCenter().k(j38.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void l0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.i1()));
            j38.f(this.currentAccount).k(j38.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void m0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        m06 m06Var = this.T;
        if (m06Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            hx5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof yx1) {
                    yx1 yx1Var = (yx1) eVar;
                    e eVar2 = lastFragment;
                    if (yx1Var.a() == this.L && yx1Var.k4 == 0) {
                        yx1Var.zb(false, null);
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
            this.e.m(xz5.e(this.U), "50_50", this.n, getMessagesController().a2(Long.valueOf(this.L)));
            if (this.W == 2) {
                p0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                eqa.B(this.currentAccount);
                tL_messageService.random_id = eqa.D();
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
                fi7 fi7Var = new fi7(this.currentAccount, tL_messageService, false, false);
                this.d0 = fi7Var;
                arrayList2.add(fi7Var);
                new ArrayList().add(tL_messageService);
                pq7.v1(this.currentAccount).E5(0, this.L, arrayList2);
                getMessagesController().t4.put(tL_messageService.local_id, m06Var);
            }
        } else {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.L));
            if (this.d0 == null && a2 != null) {
                boolean z2 = inputFile2 != null;
                a2.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                a2.photo = tL_userProfilePhoto;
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
                arrayList3.add(a2);
                getMessagesStorage().q1(arrayList3, null, false, true);
                getNotificationCenter().k(j38.e0, new Object[0]);
                j38 notificationCenter = getNotificationCenter();
                int i2 = pq7.A5;
                notificationCenter.k(2, 2);
            }
            o0(this.U, photoSize2.location, inputFile, inputFile2, videoSize, d, this.W);
            p0(false, true);
        }
        r0();
    }

    public final void n0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation == null && inputFile == null) || tLObject == null) {
                return;
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.L));
            TLRPC.UserFull b2 = pq7.v1(this.currentAccount).b2(this.L);
            if (b2 != null) {
                b2.personal_photo = tL_photos_photo.photo;
                b2.flags |= TLObject.FLAG_21;
                getMessagesStorage().p2(b2, true);
            }
            if (a2 != null) {
                TLRPC.PhotoSize y = ok4.y(arrayList, 100, false, null, false);
                TLRPC.PhotoSize y2 = ok4.y(arrayList, 1000, false, null, false);
                if (y != null && fileLocation != null) {
                    ok4.I(this.currentAccount);
                    File M = ok4.M(y, null, true, true);
                    ok4.I(this.currentAccount);
                    ok4.M(fileLocation, null, true, true).renameTo(M);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String i2 = xyb.i(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(y.location.volume_id);
                    sb2.append("_");
                    wz5.z().P(i2, xyb.i(sb2, y.location.local_id, "@50_50"), xz5.l(this.currentAccount, 1, a2));
                }
                if (y2 != null && fileLocation2 != null) {
                    ok4.I(this.currentAccount);
                    File M2 = ok4.M(y2, null, true, true);
                    ok4.I(this.currentAccount);
                    ok4.M(fileLocation2, null, true, true).renameTo(M2);
                }
                qq8.a(tL_photos_photo.photo, a2, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(a2);
                getMessagesStorage().q1(arrayList2, null, false, true);
                getMessagesController().V0(this.L);
                getNotificationCenter().k(j38.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        d61.b0(this).V(arrayList2, cn.W2(xo6.a0("UserCustomPhotoSeted", null, 2131743189, a2.first_name)), null, null).j();
                    } else {
                        d61.b0(this).V(arrayList2, cn.W2(xo6.a0("UserCustomPhotoSeted", null, 2131743189, a2.first_name)), null, null).j();
                    }
                }
            }
            this.U = null;
            r0();
        }
    }

    public final void o0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLMethod_photos_uploadContactProfilePhoto tLMethod_photos_uploadContactProfilePhoto = new TLMethod_photos_uploadContactProfilePhoto();
        tLMethod_photos_uploadContactProfilePhoto.user_id = getMessagesController().r1(this.L);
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
        getConnectionsManager().sendRequest(tLMethod_photos_uploadContactProfilePhoto, new RequestDelegate() { // from class: ty2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                cn.g3(new vy2(bz2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, j38.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        this.O = pq7.v1(this.currentAccount).c4.getBoolean("dialog_bar_exception" + this.L, false);
        TLRPC.User a2 = this.L != 0 ? getMessagesController().a2(Long.valueOf(this.L)) : null;
        m06 m06Var = this.T;
        if (m06Var != null) {
            m06Var.a = this;
            m06Var.b = this;
        }
        this.K = pq7.v1(this.currentAccount).V0(this.L);
        return a2 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, j38.k3);
        m06 m06Var = this.T;
        if (m06Var != null) {
            m06Var.c();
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
        q0();
        this.T.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        TLRPC.User a2;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (a2 = getMessagesController().a2(Long.valueOf(this.L))) == null) {
                return;
            }
            this.n.q(a2);
            this.e.invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<eb1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<eb1, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new a8((byte) 23, (Object) this, z));
        this.x.start();
    }

    public final void q0() {
        TLRPC.User a2;
        if (this.f == null || (a2 = getMessagesController().a2(Long.valueOf(this.L))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(i0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(xo6.M0(2131748041, null));
        } else {
            textView.setText(ao8.g().f("+" + i0()));
        }
        this.h.setText(xo6.d0(this.currentAccount, a2, null, null));
        if (this.U == null) {
            yg0 yg0Var = this.e;
            le0 le0Var = new le0(0, a2);
            this.n = le0Var;
            yg0Var.g(a2, le0Var);
        }
    }

    public final void r0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.L));
        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.X) != null) {
            this.Y.m(xz5.i(ok4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        le0 le0Var = this.n;
        if (le0Var == null) {
            le0Var = new le0(0, a2);
            this.n = le0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        yg0 yg0Var = this.e;
        if (fileLocation == null) {
            yg0Var.g(a2, le0Var);
        } else {
            yg0Var.m(xz5.e(fileLocation), "50_50", this.n, getMessagesController().a2(Long.valueOf(this.L)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public bz2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new m06(0, true, true);
    }
}

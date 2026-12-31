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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nu2 extends e implements ss7, gr5 {
    public rre H;
    public lu2 I;
    public rre J;
    public pf7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public mu2 S;
    public final hr5 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public wf0 Y;
    public FrameLayout Z;
    public soa a;
    public pgf a0;
    public zv3 b;
    public boolean b0;
    public zv3 c;
    public boolean c0;
    public zv3 d;
    public z77 d0;
    public wf0 e;
    public TextView f;
    public TextView h;
    public nd0 n;
    public final wue r;
    public RadialProgressView s;
    public i91 w;
    public AnimatorSet x;
    public rre y;

    public nu2(Bundle bundle, wue wueVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = wueVar;
        this.T = new hr5(0, true, true);
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    @Override // gr5
    public final void D(final k1c k1cVar, final k1c k1cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final dbd dbdVar) {
        pm.h3(new Runnable() { // from class: bu2
            @Override // java.lang.Runnable
            public final void run() {
                nu2.this.m0(photoSize2, k1cVar, k1cVar2, photoSize, dbdVar, d, z);
            }
        });
    }

    @Override // gr5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // gr5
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
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.f6));
        hashSet.add(Integer.valueOf(ave.e6));
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
    }

    @Override // gr5
    public final void b0() {
        pm.h3(new du2(this, (byte) 1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.M;
        poa poaVar = this.simpleActionBar;
        if (z) {
            poaVar.setTitle(rf6.M0(2131747884, null));
        } else {
            poaVar.setTitle(rf6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ju2(this));
        this.a = this.simpleActionBar.D(1, rf6.M0(this.M ? 2131751676 : 2131745475, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i = ave.X5;
        wue wueVar = this.r;
        bwe.h(i, wueVar, frameLayout2);
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        wf0Var.setRoundRadius(pm.M(32.0f));
        byte b2 = 5;
        this.Z.addView(this.e, g2i.d(64, 64.0f, (rf6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        i91 i91Var = new i91(this, context, paint, b2);
        this.w = i91Var;
        this.Z.addView(i91Var, g2i.d(64, 64.0f, (rf6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(pm.M(30.0f));
        this.s.setProgressColor(-1);
        final byte b3 = 0;
        this.s.setNoProgress(false);
        this.Z.addView(this.s, g2i.d(64, 64.0f, (rf6.a0 ? 5 : 3) | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        p0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        bwe.X(textView, ave.A6, wueVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        this.f.setGravity(rf6.a0 ? 5 : 3);
        this.f.setTypeface(pm.o());
        FrameLayout frameLayout3 = this.Z;
        TextView textView3 = this.f;
        boolean z2 = rf6.a0;
        TextView m = qp8.m(frameLayout3, textView3, g2i.d(-2, -2.0f, (z2 ? 5 : 3) | 48, z2 ? 0.0f : 94.0f, 25.66f, z2 ? 94.0f : 0.0f, 0.0f), context);
        this.h = m;
        bwe.X(m, ave.u6, wueVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        this.h.setGravity(rf6.a0 ? 5 : 3);
        FrameLayout frameLayout4 = this.Z;
        TextView textView4 = this.h;
        boolean z3 = rf6.a0;
        frameLayout4.addView(textView4, g2i.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : 94.0f, 49.66f, z3 ? 94.0f : 0.0f, 0.0f));
        zv3 zv3Var = new zv3(context, rf6.M0(2131750612, null), false, false, -1, this.r);
        this.b = zv3Var;
        zv3Var.d.setImeOptions(5);
        bwe.h(i, wueVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hu2
            public final /* synthetic */ nu2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b4 = b3;
                nu2 nu2Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 == 5) {
                            nu2Var.c.d.requestFocus();
                            yv3 yv3Var = nu2Var.c.d;
                            yv3Var.setSelection(yv3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            nu2Var.a.performClick();
                        } else if (i2 == 5) {
                            nu2Var.d.d.requestFocus();
                            nu2Var.d.d.setSelection(nu2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            nu2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.b.d.setOnFocusChangeListener(new ku2());
        this.b.setText(this.Q);
        zv3 zv3Var2 = new zv3(context, rf6.M0(2131748668, null), false, false, -1, this.r);
        this.c = zv3Var2;
        zv3Var2.d.setImeOptions(5);
        bwe.h(i, wueVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hu2
            public final /* synthetic */ nu2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b4 = b;
                nu2 nu2Var = this.b;
                switch (b4) {
                    case 0:
                        if (i2 == 5) {
                            nu2Var.c.d.requestFocus();
                            yv3 yv3Var = nu2Var.c.d;
                            yv3Var.setSelection(yv3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            nu2Var.a.performClick();
                        } else if (i2 == 5) {
                            nu2Var.d.d.requestFocus();
                            nu2Var.d.d.setSelection(nu2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            nu2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.c.setText(this.R);
        zv3 zv3Var3 = new zv3(context, rf6.M0(2131754388, null), true, true, getMessagesController().r4.L.f(), this.r);
        this.d = zv3Var3;
        bwe.G(zv3Var3.d, ave.Rc, wueVar);
        this.d.d.setImeOptions(6);
        bwe.h(i, wueVar, this.d);
        final byte b4 = 2;
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hu2
            public final /* synthetic */ nu2 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView5, int i2, KeyEvent keyEvent) {
                byte b42 = b4;
                nu2 nu2Var = this.b;
                switch (b42) {
                    case 0:
                        if (i2 == 5) {
                            nu2Var.c.d.requestFocus();
                            yv3 yv3Var = nu2Var.c.d;
                            yv3Var.setSelection(yv3Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i2 == 6) {
                            nu2Var.a.performClick();
                        } else if (i2 == 5) {
                            nu2Var.d.d.requestFocus();
                            nu2Var.d.d.setSelection(nu2Var.c.d.length());
                        }
                        break;
                    default:
                        if (i2 == 6) {
                            nu2Var.a.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (!this.M) {
            final s8d b22 = getMessagesController().b2(Long.valueOf(this.L));
            rre rreVar = new rre(context, wueVar);
            this.y = rreVar;
            rreVar.o(R.drawable.msg_addphoto, rf6.a0(null, null, 2131743811, b22.first_name), true);
            this.y.setBackground(ave.K0(wueVar, true));
            rre rreVar2 = this.y;
            int i2 = ave.p6;
            int i3 = ave.o6;
            rreVar2.g(i2, i3);
            final a79 a79Var = new a79(R.raw.photo_suggest_icon, pm.M(50.0f), pm.M(50.0f), false, null);
            this.y.e.setTranslationX(-pm.M(8.0f));
            this.y.e.setAnimation(a79Var);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: iu2
                public final /* synthetic */ nu2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b3;
                    final a79 a79Var2 = a79Var;
                    s8d s8dVar = b22;
                    final nu2 nu2Var = this.b;
                    final byte b6 = 1;
                    final byte b7 = 0;
                    switch (b5) {
                        case 0:
                            nu2Var.V = (byte) 1;
                            hr5 hr5Var = nu2Var.T;
                            hr5Var.P = s8dVar;
                            q9d q9dVar = s8dVar.photo;
                            hr5Var.n((q9dVar != null ? q9dVar.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: eu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b6;
                                    a79 a79Var3 = a79Var2;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            a79Var2.I(0);
                            a79Var2.L(43);
                            nu2Var.y.e.d();
                            break;
                        default:
                            nu2Var.V = (byte) 2;
                            hr5 hr5Var2 = nu2Var.T;
                            hr5Var2.P = s8dVar;
                            q9d q9dVar2 = s8dVar.photo;
                            hr5Var2.n((q9dVar2 != null ? q9dVar2.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: eu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b7;
                                    a79 a79Var3 = a79Var2;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            a79Var2.I(0);
                            a79Var2.L(43);
                            nu2Var.H.e.d();
                            break;
                    }
                }
            });
            rre rreVar3 = new rre(context, wueVar);
            this.H = rreVar3;
            rreVar3.o(R.drawable.msg_addphoto, rf6.a0(null, null, 2131743092, b22.first_name), false);
            this.H.setBackground(ave.K0(wueVar, true));
            this.H.g(i2, i3);
            final a79 a79Var2 = new a79(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
            this.H.e.setTranslationX(-pm.M(8.0f));
            this.H.e.setAnimation(a79Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) { // from class: iu2
                public final /* synthetic */ nu2 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b5 = b;
                    final a79 a79Var22 = a79Var2;
                    s8d s8dVar = b22;
                    final nu2 nu2Var = this.b;
                    final byte b6 = 1;
                    final byte b7 = 0;
                    switch (b5) {
                        case 0:
                            nu2Var.V = (byte) 1;
                            hr5 hr5Var = nu2Var.T;
                            hr5Var.P = s8dVar;
                            q9d q9dVar = s8dVar.photo;
                            hr5Var.n((q9dVar != null ? q9dVar.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: eu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b6;
                                    a79 a79Var3 = a79Var22;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 2);
                            a79Var22.I(0);
                            a79Var22.L(43);
                            nu2Var.y.e.d();
                            break;
                        default:
                            nu2Var.V = (byte) 2;
                            hr5 hr5Var2 = nu2Var.T;
                            hr5Var2.P = s8dVar;
                            q9d q9dVar2 = s8dVar.photo;
                            hr5Var2.n((q9dVar2 != null ? q9dVar2.photo_small : null) != null, new ud((byte) 10), new DialogInterface.OnDismissListener() { // from class: eu2
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b8 = b7;
                                    a79 a79Var3 = a79Var22;
                                    nu2 nu2Var2 = nu2Var;
                                    switch (b8) {
                                        case 0:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(86);
                                                nu2Var2.H.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                        default:
                                            if (!nu2Var2.T.g()) {
                                                a79Var3.L(85);
                                                nu2Var2.y.e.d();
                                                break;
                                            } else {
                                                a79Var3.J(0, false, false);
                                                break;
                                            }
                                    }
                                }
                            }, 1);
                            a79Var22.I(0);
                            a79Var22.L(43);
                            nu2Var.H.e.d();
                            break;
                    }
                }
            });
            this.Y = new wf0(context);
            this.I = new lu2(this, context, wueVar);
            nd0 nd0Var = this.n;
            if (nd0Var == null) {
                nd0Var = new nd0(0, b22);
                this.n = nd0Var;
            }
            this.Y.g(b22.photo, nd0Var);
            this.I.addView(this.Y, g2i.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(rf6.M0(2131745616, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(ave.K0(wueVar, true));
            this.I.g(i2, i3);
            this.I.setOnClickListener(new b0(this, context, b22, (byte) 26));
            rre rreVar4 = new rre(context, wueVar);
            this.J = rreVar4;
            rreVar4.o(R.drawable.menu_birthday, rf6.a0(null, null, 2131743091, new Object[0]), false);
            this.J.setBackground(ave.K0(wueVar, true));
            this.J.g(i2, i3);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(pm.M(4.0f));
            this.J.setOnClickListener(new sc1((Object) this, (Object) b22, (byte) 23));
            t8d c2 = getMessagesController().c2(this.L);
            if (c2 != null) {
                TLRPC.Photo photo = c2.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = c2.fallback_photo;
                }
            }
            r0();
        }
        pgf pgfVar = new pgf(this, new z82(this, (byte) 10), new mm2(this, b4), null);
        this.a0 = pgfVar;
        pgfVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new ak1(this, frameLayout, b4));
        frameLayout.addView(this.a0, g2i.e(-1, -1, ws7.D1));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pf7 pf7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = gg7.A5;
            if ((intValue & 2) == 0 && (intValue & 4) == 0) {
                return;
            }
            q0();
            return;
        }
        if (i == ws7.k3 && (pf7Var = (pf7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(pf7Var.b);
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

    @Override // gr5
    public final boolean e() {
        return this.W != 1;
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        return this.r;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final String i0() {
        s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        return (b2 == null || TextUtils.isEmpty(b2.phone)) ? this.P : b2.phone;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(elb elbVar) {
        pne pneVar = new pne();
        pneVar.id = getMessagesController().s1(this.L);
        pneVar.birthday = elbVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(pneVar, new hg(this, (byte) 15));
    }

    public final void k0(s8d s8dVar) {
        this.U = null;
        o0(null, null, null, null, null, 0.0d, 2);
        s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        b2.photo.personal = false;
        t8d c2 = gg7.w1(this.currentAccount).c2(this.L);
        if (c2 != null) {
            c2.personal_photo = null;
            c2.flags &= -2097153;
            getMessagesStorage().r2(c2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            b2.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = le4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(arrayList, 1000, false, null, false);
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
        arrayList2.add(s8dVar);
        getMessagesStorage().s1(arrayList2, null, false, true);
        r0();
        getNotificationCenter().k(ws7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void l0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.j1()));
            ws7.f(this.currentAccount).k(ws7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void m0(TLRPC.PhotoSize photoSize, k1c k1cVar, k1c k1cVar2, TLRPC.PhotoSize photoSize2, dbd dbdVar, double d, boolean z) {
        hr5 hr5Var = this.T;
        if (hr5Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            fo5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof wu1) {
                    wu1 wu1Var = (wu1) eVar;
                    e eVar2 = lastFragment;
                    if (wu1Var.a() == this.L && wu1Var.k4 == 0) {
                        wu1Var.Db(false, null);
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
        if (k1cVar == null && k1cVar2 == null) {
            this.e.n(tq5.e(this.U), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
            if (this.W == 2) {
                p0(true, false);
            } else {
                whc whcVar = new whc();
                hba.B(this.currentAccount);
                whcVar.random_id = hba.D();
                whcVar.dialog_id = this.L;
                whcVar.unread = true;
                whcVar.out = true;
                int i = getUserConfig().i();
                whcVar.id = i;
                whcVar.local_id = i;
                wnc wncVar = new wnc();
                whcVar.from_id = wncVar;
                wncVar.user_id = getUserConfig().e();
                whcVar.flags |= 256;
                wnc wncVar2 = new wnc();
                whcVar.peer_id = wncVar2;
                wncVar2.user_id = this.L;
                whcVar.date = getConnectionsManager().getCurrentTime();
                tdc tdcVar = new tdc();
                whcVar.action = tdcVar;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                tdcVar.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                tdcVar.photo.sizes.add(photoSize2);
                tdcVar.video = z;
                tdcVar.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                z77 z77Var = new z77(this.currentAccount, whcVar, false, false);
                this.d0 = z77Var;
                arrayList2.add(z77Var);
                new ArrayList().add(whcVar);
                gg7.w1(this.currentAccount).E5(0, this.L, arrayList2);
                getMessagesController().t4.put(whcVar.local_id, hr5Var);
            }
        } else {
            s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
            if (this.d0 == null && b2 != null) {
                boolean z2 = k1cVar2 != null;
                b2.flags |= 32;
                r9d r9dVar = new r9d();
                b2.photo = r9dVar;
                r9dVar.personal = true;
                r9dVar.photo_id = 0L;
                r9dVar.has_video = z2;
                if (photoSize != null) {
                    r9dVar.photo_small = photoSize.location;
                }
                if (photoSize2 != null) {
                    r9dVar.photo_big = photoSize2.location;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(b2);
                getMessagesStorage().s1(arrayList3, null, false, true);
                getNotificationCenter().k(ws7.e0, new Object[0]);
                ws7 notificationCenter = getNotificationCenter();
                int i2 = gg7.A5;
                notificationCenter.k(2, 2);
            }
            o0(this.U, photoSize2.location, k1cVar, k1cVar2, dbdVar, d, this.W);
            p0(false, true);
        }
        r0();
    }

    public final void n0(TLRPC.FileLocation fileLocation, k1c k1cVar, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation == null && k1cVar == null) || tLObject == null) {
                return;
            }
            jsd jsdVar = (jsd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = jsdVar.photo.sizes;
            s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
            t8d c2 = gg7.w1(this.currentAccount).c2(this.L);
            if (c2 != null) {
                c2.personal_photo = jsdVar.photo;
                c2.flags |= TLObject.FLAG_21;
                getMessagesStorage().r2(c2, true);
            }
            if (b2 != null) {
                TLRPC.PhotoSize y = le4.y(arrayList, 100, false, null, false);
                TLRPC.PhotoSize y2 = le4.y(arrayList, 1000, false, null, false);
                if (y != null && fileLocation != null) {
                    le4.I(this.currentAccount);
                    File M = le4.M(y, null, true, true);
                    le4.I(this.currentAccount);
                    le4.M(fileLocation, null, true, true).renameTo(M);
                    StringBuilder sb = new StringBuilder();
                    sb.append(fileLocation.volume_id);
                    sb.append("_");
                    String l = loa.l(sb, fileLocation.local_id, "@50_50");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(y.location.volume_id);
                    sb2.append("_");
                    sq5.z().P(l, loa.l(sb2, y.location.local_id, "@50_50"), tq5.l(this.currentAccount, 1, b2));
                }
                if (y2 != null && fileLocation2 != null) {
                    le4.I(this.currentAccount);
                    File M2 = le4.M(y2, null, true, true);
                    le4.I(this.currentAccount);
                    le4.M(fileLocation2, null, true, true).renameTo(M2);
                }
                ze8.a(jsdVar.photo, b2, true);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(b2);
                getMessagesStorage().s1(arrayList2, null, false, true);
                getMessagesController().W0(this.L);
                getNotificationCenter().k(ws7.e0, new Object[0]);
                getNotificationCenter().k(2, 2);
                if (getParentActivity() != null) {
                    if (i == 2) {
                        j41.b0(this).V(arrayList2, pm.X2(rf6.a0("UserCustomPhotoSeted", null, 2131743156, b2.first_name)), null, null).j();
                    } else {
                        j41.b0(this).V(arrayList2, pm.X2(rf6.a0("UserCustomPhotoSeted", null, 2131743156, b2.first_name)), null, null).j();
                    }
                }
            }
            this.U = null;
            r0();
        }
    }

    public final void o0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, k1c k1cVar, final k1c k1cVar2, dbd dbdVar, double d, final int i) {
        ble bleVar = new ble();
        bleVar.user_id = getMessagesController().s1(this.L);
        if (k1cVar != null) {
            bleVar.file = k1cVar;
            bleVar.flags |= 1;
        }
        if (k1cVar2 != null) {
            bleVar.video = k1cVar2;
            int i2 = bleVar.flags;
            bleVar.video_start_ts = d;
            bleVar.flags = i2 | 6;
        }
        if (dbdVar != null) {
            bleVar.flags |= 32;
            bleVar.video_emoji_markup = dbdVar;
        }
        if (i == 1) {
            bleVar.suggest = true;
            bleVar.flags |= 8;
        } else {
            bleVar.save = true;
            bleVar.flags |= 16;
        }
        getConnectionsManager().sendRequest(bleVar, new RequestDelegate() { // from class: fu2
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, jxb jxbVar) {
                pm.h3(new gu2(nu2.this, fileLocation, k1cVar2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ws7.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        this.O = gg7.w1(this.currentAccount).c4.getBoolean("dialog_bar_exception" + this.L, false);
        s8d b2 = this.L != 0 ? getMessagesController().b2(Long.valueOf(this.L)) : null;
        hr5 hr5Var = this.T;
        if (hr5Var != null) {
            hr5Var.a = this;
            hr5Var.b = this;
        }
        this.K = gg7.w1(this.currentAccount).W0(this.L);
        return b2 != null && super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ws7.k3);
        hr5 hr5Var = this.T;
        if (hr5Var != null) {
            hr5Var.c();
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
        s8d b2;
        try {
            super.onThemeColorsChanged();
            if (this.e == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
                return;
            }
            this.n.p(b2);
            this.e.invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<i91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<i91, Float>) property2, 0.0f));
        }
        this.x.setDuration(180L);
        this.x.addListener(new a8((Object) this, z, (byte) 23));
        this.x.start();
    }

    public final void q0() {
        s8d b2;
        if (this.f == null || (b2 = getMessagesController().b2(Long.valueOf(this.L))) == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(i0());
        TextView textView = this.f;
        if (isEmpty) {
            textView.setText(rf6.M0(2131748011, null));
        } else {
            textView.setText(oc8.g().f("+" + i0()));
        }
        this.h.setText(rf6.d0(this.currentAccount, b2, null, null));
        if (this.U == null) {
            wf0 wf0Var = this.e;
            nd0 nd0Var = new nd0(0, b2);
            this.n = nd0Var;
            wf0Var.g(b2, nd0Var);
        }
    }

    public final void r0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(this.L));
        q9d q9dVar = b2.photo;
        if (q9dVar != null && q9dVar.personal && (photo = this.X) != null) {
            this.Y.n(tq5.j(le4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        nd0 nd0Var = this.n;
        if (nd0Var == null) {
            nd0Var = new nd0(0, b2);
            this.n = nd0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        wf0 wf0Var = this.e;
        if (fileLocation == null) {
            wf0Var.g(b2, nd0Var);
        } else {
            wf0Var.n(tq5.e(fileLocation), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public nu2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new hr5(0, true, true);
    }
}

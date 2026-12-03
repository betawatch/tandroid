// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r8 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        s87 s87Var;
        a aVar;
        a aVar2;
        ara araVar;
        ara araVar2;
        int i2;
        int i3;
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((u8) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((os) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((ts) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                f30 f30Var = (f30) obj;
                if (i != -1) {
                    f30Var.E0(i);
                    break;
                } else {
                    f30Var.dismiss();
                    break;
                }
            case 4:
                if (i == -1) {
                    ((tu9) obj).finishFragment();
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((t70) obj).finishFragment();
                    break;
                }
                break;
            case 6:
                ae0 ae0Var = (ae0) obj;
                if (i != -1) {
                    if (i == 1) {
                        ae0Var.c0();
                        break;
                    }
                } else if (ae0Var.onBackPressed(true)) {
                    ae0Var.finishFragment();
                    break;
                }
                break;
            case 7:
                an0 an0Var = (an0) obj;
                HashSet hashSet = an0Var.y;
                if (i != -1) {
                    if (i != R.id.menu_delete) {
                        if (i == R.id.menu_link) {
                            an0Var.h0();
                            break;
                        }
                    } else {
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        HashSet hashSet3 = new HashSet();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            int intValue = ((Integer) it.next()).intValue();
                            ArrayList arrayList2 = an0Var.e.a;
                            int size = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 < size) {
                                    Object obj2 = arrayList2.get(i4);
                                    i4++;
                                    s87Var = (s87) obj2;
                                    if (s87Var == null || s87Var.e1() != intValue) {
                                    }
                                } else {
                                    s87Var = null;
                                }
                            }
                            db dbVar = an0Var.f;
                            if (dbVar != null && s87Var == null) {
                                ArrayList arrayList3 = dbVar.a;
                                int size2 = arrayList3.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj3 = arrayList3.get(i5);
                                        i5++;
                                        s87 s87Var2 = (s87) obj3;
                                        if (s87Var2 != null && s87Var2.e1() == intValue) {
                                            s87Var = s87Var2;
                                        }
                                    }
                                }
                            }
                            if (s87Var != null) {
                                arrayList.add(s87Var);
                                hashSet3.add(Integer.valueOf(s87Var.e1()));
                                hashSet2.add(fb.a(s87Var));
                            }
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, an0Var.getResourceProvider(), an0Var.getParentActivity());
                        String G = of6.G(hashSet3.size(), "DeleteOptionsTitle", new Object[0]);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = G;
                        pdVar.U = of6.N0(hashSet3.size() == 1 ? "AreYouSureUnsaveSingleMessage" : "AreYouSureUnsaveFewMessages");
                        alertDialog$Builder.j(of6.M0(2131751555, null), new o(an0Var, hashSet3, (byte) 18));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                        alertDialog$Builder.c(-1);
                        alertDialog$Builder.o();
                        break;
                    }
                } else {
                    aVar = ((e) an0Var).actionBar;
                    if (!aVar.B()) {
                        an0Var.finishFragment();
                        break;
                    } else {
                        aVar2 = ((e) an0Var).actionBar;
                        aVar2.A();
                        hashSet.clear();
                        ol.e0(an0Var.a, new ym0(b2));
                        break;
                    }
                }
                break;
            case 8:
                if (i == -1) {
                    ((sp0) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                ((os0) obj).g0(i);
                break;
            case 10:
                if (i == -1) {
                    ((yt0) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((lz0) obj).dismiss();
                    break;
                }
                break;
            case 12:
                e51 e51Var = (e51) obj;
                if (i != -1) {
                    if (i == 1) {
                        e51Var.k0();
                        break;
                    }
                } else if (e51Var.onBackPressed(true)) {
                    e51Var.finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((b71) obj).finishFragment();
                    break;
                }
                break;
            case 14:
                x71 x71Var = (x71) obj;
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                x71Var.h0(true);
                                break;
                            }
                        } else {
                            x71Var.h0(false);
                            break;
                        }
                    } else {
                        x71Var.i0();
                        break;
                    }
                } else {
                    araVar = ((e) x71Var).simpleActionBar;
                    if (!araVar.N()) {
                        x71Var.finishFragment();
                        break;
                    } else {
                        b81 b81Var = x71Var.e0;
                        if (b81Var != null) {
                            b81Var.d();
                        }
                        j71 j71Var = x71Var.N;
                        if (j71Var != null) {
                            j71Var.f(false);
                            x71Var.N.e();
                            break;
                        }
                    }
                }
                break;
            case 15:
                j91 j91Var = (j91) obj;
                if (i == -1) {
                    if (j91Var.Q != 0 || j91Var.R != 0 || j91Var.H) {
                        j91Var.H = false;
                        j91Var.Q = 0;
                        j91Var.R = 0;
                        j91Var.C0();
                        j91Var.t0();
                        break;
                    } else {
                        j91Var.finishFragment();
                        break;
                    }
                }
                break;
            case 16:
                ia1 ia1Var = (ia1) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                ia1Var.l0(false);
                                t31 J = (ia1Var.s ? b41.Y() : b41.b0(ia1Var)).J(R.raw.contact_check, ol.T2(of6.M0(2131749205, null)), of6.M0(2131743526, null), 5000, true, new ss0(this, (byte) 16));
                                J.j = 5000;
                                J.j();
                                break;
                            }
                        } else {
                            ia1Var.n0(true);
                            break;
                        }
                    } else {
                        ia1Var.n0(false);
                        break;
                    }
                } else {
                    araVar2 = ((e) ia1Var).simpleActionBar;
                    if (!araVar2.N()) {
                        ia1Var.finishFragment();
                        break;
                    } else {
                        ia1Var.e0(true);
                        break;
                    }
                }
                break;
            case 17:
                if (i == -1) {
                    ((lb1) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                jf1 jf1Var = (jf1) obj;
                if (i != -1) {
                    if (i == 1 && jf1Var.a.getText().length() != 0) {
                        jf1Var.Z();
                        jf1Var.finishFragment();
                        break;
                    }
                } else {
                    jf1Var.finishFragment();
                    break;
                }
                break;
            case 19:
                wf1 wf1Var = (wf1) obj;
                if (i != -1) {
                    if (i == 1) {
                        wf1Var.l0();
                        wf1Var.k0();
                        break;
                    }
                } else {
                    wf1Var.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((xg1) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                xi1 xi1Var = (xi1) obj;
                if (i != -1) {
                    if (i == 1) {
                        FrameLayout frameLayout = (FrameLayout) xi1Var.getParentActivity().getWindow().getDecorView();
                        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        xi1Var.M.setAlpha(0.0f);
                        frameLayout.draw(canvas);
                        xi1Var.M.setAlpha(1.0f);
                        Paint paint = new Paint(1);
                        paint.setColor(-16777216);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        Paint paint2 = new Paint(1);
                        paint2.setFilterBitmap(true);
                        int[] iArr = new int[2];
                        xi1Var.M.getLocationInWindow(iArr);
                        float f = iArr[0];
                        float f2 = iArr[1];
                        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + ol.n;
                        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                        hi1 hi1Var = new hi1(xi1Var, xi1Var.getParentActivity(), canvas, (xi1Var.M.getMeasuredWidth() / 2.0f) + f, (xi1Var.M.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 0);
                        xi1Var.n0 = hi1Var;
                        hi1Var.setOnTouchListener(new p8((byte) 25));
                        xi1Var.o0 = 0.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        xi1Var.p0 = ofFloat;
                        ofFloat.addUpdateListener(new ii1(xi1Var, b2));
                        xi1Var.p0.addListener(new z81((Object) xi1Var, (byte) 6));
                        xi1Var.p0.setDuration(400L);
                        xi1Var.p0.setInterpolator(fv3.e);
                        xi1Var.p0.start();
                        frameLayout.addView(xi1Var.n0, new ViewGroup.LayoutParams(-1, -1));
                        ol.d3(new ci1(xi1Var, (byte) 1));
                        break;
                    }
                } else if (xi1Var.b >= xi1Var.Z0() && xi1Var.U0()) {
                    xi1Var.c1();
                    break;
                } else {
                    xi1Var.finishFragment();
                    break;
                }
                break;
            case 22:
                hj1 hj1Var = (hj1) obj;
                long j = hj1Var.k0;
                yi1 yi1Var = hj1Var.x0;
                if (i != -1) {
                    if (i == 1) {
                        int i6 = hj1Var.j0;
                        if (i6 != 0) {
                            if (i6 == 1) {
                                if (hj1Var.c0) {
                                    iic iicVar = hj1Var.v0;
                                    if (iicVar != null) {
                                        iicVar.a(hj1Var, Long.valueOf(j));
                                    }
                                } else if (hj1Var.y.length() == 0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(hj1Var.getParentActivity());
                                    String M0 = of6.M0(2131752278, null);
                                    pd pdVar2 = alertDialog$Builder2.a;
                                    pdVar2.S = M0;
                                    pdVar2.U = of6.M0(2131752279, null);
                                    alertDialog$Builder2.j(of6.M0(2131751998, null), null);
                                    hj1Var.showDialog(pdVar2);
                                    break;
                                } else if (!hj1Var.b0) {
                                    Vibrator vibrator = (Vibrator) hj1Var.getParentActivity().getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                    }
                                    ol.A3(hj1Var.W);
                                    break;
                                } else {
                                    ol.e3(yi1Var, 200L);
                                    i2 = ((e) hj1Var).currentAccount;
                                    yg7 s1 = yg7.s1(i2);
                                    long j2 = hj1Var.k0;
                                    String str = hj1Var.Z;
                                    Runnable runnable = new Runnable(this) { // from class: dj1
                                        public final /* synthetic */ r8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b2;
                                            r8 r8Var = this.b;
                                            switch (b4) {
                                                case 0:
                                                    hj1 hj1Var2 = (hj1) r8Var.b;
                                                    hj1Var2.m0(false);
                                                    iic iicVar2 = hj1Var2.v0;
                                                    if (iicVar2 != null) {
                                                        iicVar2.a(hj1Var2, Long.valueOf(hj1Var2.k0));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    hj1 hj1Var3 = (hj1) r8Var.b;
                                                    hj1Var3.m0(false);
                                                    iic iicVar3 = hj1Var3.v0;
                                                    if (iicVar3 != null) {
                                                        iicVar3.a(hj1Var3, Long.valueOf(hj1Var3.k0));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    Runnable runnable2 = new Runnable(this) { // from class: dj1
                                        public final /* synthetic */ r8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            r8 r8Var = this.b;
                                            switch (b4) {
                                                case 0:
                                                    hj1 hj1Var2 = (hj1) r8Var.b;
                                                    hj1Var2.m0(false);
                                                    iic iicVar2 = hj1Var2.v0;
                                                    if (iicVar2 != null) {
                                                        iicVar2.a(hj1Var2, Long.valueOf(hj1Var2.k0));
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    hj1 hj1Var3 = (hj1) r8Var.b;
                                                    hj1Var3.m0(false);
                                                    iic iicVar3 = hj1Var3.v0;
                                                    if (iicVar3 != null) {
                                                        iicVar3.a(hj1Var3, Long.valueOf(hj1Var3.k0));
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    };
                                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                                    tL_channels_updateUsername.channel = s1.h1(j2);
                                    tL_channels_updateUsername.username = str;
                                    s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new xd7(s1, j2, str, runnable, hj1Var, tL_channels_updateUsername, runnable2), 64);
                                }
                                if (hj1Var.v0 == null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("step", 2);
                                    bundle.putLong("chatId", j);
                                    bundle.putInt("chatType", 2);
                                    hj1Var.presentFragment(new lg5(bundle), true);
                                    break;
                                }
                            }
                        } else if (hj1Var.getParentActivity() != null) {
                            if (!hj1Var.t0) {
                                if (hj1Var.d.a.length() != 0) {
                                    hj1Var.t0 = true;
                                    ol.e3(yi1Var, 200L);
                                    if (!hj1Var.x.g()) {
                                        i3 = ((e) hj1Var).currentAccount;
                                        hj1Var.u0 = Integer.valueOf(yg7.s1(i3).S(hj1Var.d.getText().toString(), new ArrayList(), hj1Var.y.getText().toString(), 2, false, null, null, -1, hj1Var));
                                        break;
                                    } else {
                                        hj1Var.s0 = true;
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) hj1Var.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    ol.A3(hj1Var.d);
                                    break;
                                }
                            } else {
                                hj1Var.k0();
                                break;
                            }
                        }
                    }
                } else if (!hj1Var.t0) {
                    hj1Var.finishFragment();
                    break;
                } else {
                    hj1Var.k0();
                    break;
                }
                break;
            case 23:
                ha2 ha2Var = (ha2) obj;
                if (i == -1 && !ha2Var.d0(true)) {
                    ha2Var.finishFragment();
                    break;
                }
                break;
            case 24:
                ua2 ua2Var = (ua2) obj;
                if (i != -1) {
                    if (i == 1) {
                        ua2Var.o0();
                        break;
                    }
                } else if (ua2Var.c0(true)) {
                    ua2Var.finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((cc2) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ue2) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                gf2 gf2Var = (gf2) obj;
                if (i != -1) {
                    if (i == 1) {
                        gf2Var.o0(true);
                        break;
                    }
                } else if (gf2Var.c0(true)) {
                    gf2Var.finishFragment();
                    break;
                }
                break;
            case 28:
                rh2 rh2Var = (rh2) obj;
                if (i != -1) {
                    if (i == 1) {
                        rh2Var.y0();
                        break;
                    }
                } else if (rh2Var.h0(true)) {
                    rh2Var.finishFragment();
                    break;
                }
                break;
            default:
                bi2 bi2Var = (bi2) obj;
                if (i != -1) {
                    if (i == 1) {
                        bi2Var.f0();
                        break;
                    }
                } else if (bi2Var.onBackPressed(true)) {
                    bi2Var.finishFragment();
                    break;
                }
                break;
        }
    }
}

// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qma extends qb9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public qma(Context context) {
        this.c = (byte) 3;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ch3 ch3Var = new ch3();
        ch3Var.a = rf6.M0(2131743584, null);
        ch3Var.b = rf6.M0(2131743576, null);
        ch3Var.c = (byte) 0;
        ch3Var.d = (byte) 0;
        ch3Var.e = true;
        ch3Var.f = false;
        ch3Var.g = (byte) 0;
        ch3Var.h = currentTimeMillis;
        ch3Var.i = false;
        ch3Var.j = false;
        ch3Var.k = 2;
        arrayList.add(ch3Var);
        ch3 ch3Var2 = new ch3();
        ch3Var2.a = rf6.M0(2131743583, null);
        ch3Var2.b = rf6.M0(2131743575, null);
        ch3Var2.c = (byte) 1;
        ch3Var2.d = (byte) 2;
        ch3Var2.e = false;
        ch3Var2.f = false;
        ch3Var2.g = (byte) 0;
        ch3Var2.h = currentTimeMillis - 3600;
        ch3Var2.i = false;
        ch3Var2.j = false;
        ch3Var2.k = -1;
        arrayList.add(ch3Var2);
        ch3 ch3Var3 = new ch3();
        ch3Var3.a = rf6.M0(2131743582, null);
        ch3Var3.b = rf6.M0(2131743574, null);
        ch3Var3.c = (byte) 2;
        ch3Var3.d = (byte) 3;
        ch3Var3.e = false;
        ch3Var3.f = true;
        ch3Var3.g = (byte) 0;
        ch3Var3.h = currentTimeMillis - 7200;
        ch3Var3.i = false;
        ch3Var3.j = true;
        ch3Var3.k = -1;
        arrayList.add(ch3Var3);
        ch3 ch3Var4 = new ch3();
        ch3Var4.a = rf6.M0(2131743581, null);
        ch3Var4.b = rf6.M0(2131743573, null);
        ch3Var4.c = (byte) 3;
        ch3Var4.d = (byte) 0;
        ch3Var4.e = false;
        ch3Var4.f = false;
        ch3Var4.g = (byte) 2;
        ch3Var4.h = currentTimeMillis - 10800;
        ch3Var4.i = false;
        ch3Var4.j = false;
        ch3Var4.k = -1;
        arrayList.add(ch3Var4);
        ch3 ch3Var5 = new ch3();
        ch3Var5.a = rf6.M0(2131743580, null);
        ch3Var5.b = rf6.M0(2131743572, null);
        ch3Var5.c = (byte) 4;
        ch3Var5.d = (byte) 0;
        ch3Var5.e = false;
        ch3Var5.f = false;
        ch3Var5.g = (byte) 1;
        ch3Var5.h = currentTimeMillis - 14400;
        ch3Var5.i = false;
        ch3Var5.j = false;
        ch3Var5.k = 2;
        arrayList.add(ch3Var5);
        ch3 ch3Var6 = new ch3();
        ch3Var6.a = rf6.M0(2131743579, null);
        ch3Var6.b = rf6.M0(2131743571, null);
        ch3Var6.c = (byte) 5;
        ch3Var6.d = (byte) 0;
        ch3Var6.e = false;
        ch3Var6.f = false;
        ch3Var6.g = (byte) 0;
        ch3Var6.h = currentTimeMillis - 18000;
        ch3Var6.i = false;
        ch3Var6.j = false;
        ch3Var6.k = -1;
        arrayList.add(ch3Var6);
        ch3 ch3Var7 = new ch3();
        ch3Var7.a = rf6.M0(2131743578, null);
        ch3Var7.b = rf6.M0(2131743570, null);
        ch3Var7.c = (byte) 6;
        ch3Var7.d = (byte) 0;
        ch3Var7.e = false;
        ch3Var7.f = false;
        ch3Var7.g = (byte) 0;
        ch3Var7.h = currentTimeMillis - 21600;
        ch3Var7.i = true;
        ch3Var7.j = false;
        ch3Var7.k = -1;
        arrayList.add(ch3Var7);
        ch3 ch3Var8 = new ch3();
        ch3Var8.a = rf6.M0(2131743577, null);
        ch3Var8.b = rf6.M0(2131743569, null);
        ch3Var8.c = (byte) 0;
        ch3Var8.d = (byte) 0;
        ch3Var8.e = false;
        ch3Var8.f = false;
        ch3Var8.g = (byte) 0;
        ch3Var8.h = currentTimeMillis - 25200;
        ch3Var8.i = true;
        ch3Var8.j = false;
        ch3Var8.k = -1;
        arrayList.add(ch3Var8);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                if (rc9Var.f != 1) {
                    break;
                }
                break;
            case 4:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 5:
                break;
            default:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // vb9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ih6.g() + 1;
            case 1:
                return ((m7b) obj).c.size();
            case 2:
                ArrayList arrayList = ((bib) this.d).x;
                if (arrayList != null) {
                    return arrayList.size();
                }
                return 0;
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
                    return 0;
                }
                return twoStepVerificationActivity.Z;
            case 5:
                return ((trf) obj).h.size();
            default:
                return ((WallpapersListActivity) obj).a;
        }
    }

    @Override // vb9
    public final long c(int i) {
        switch (this.c) {
            case 2:
                if (((bib) this.d).x == null) {
                    return 0L;
                }
                return ((yv6) r1.get(i)).a.hashCode();
            case 5:
                return ((qrf) ((trf) this.e).h.get(i)).a;
            default:
                return super.c(i);
        }
    }

    @Override // vb9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return i != 0 ? 0 : 1;
            case 1:
            case 2:
            default:
                return super.d(i);
            case 3:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 4:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.R || i == twoStepVerificationActivity.Y) {
                    return 1;
                }
                if (i == twoStepVerificationActivity.S) {
                    return 2;
                }
                if (i != twoStepVerificationActivity.U) {
                    return i == twoStepVerificationActivity.V ? 4 : 0;
                }
                return 3;
            case 5:
                return 0;
            case 6:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                i2 = wallpapersListActivity.uploadImageRow;
                if (i == i2 || i == wallpapersListActivity.h || i == wallpapersListActivity.b || i == wallpapersListActivity.e) {
                    return 0;
                }
                return (i == wallpapersListActivity.f || i == wallpapersListActivity.n) ? 3 : 2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0155, code lost:
    
        if (((int) (r6.h * 100.0f)) == ((int) (r3.Y * 100.0f))) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x012b, code lost:
    
        if (r6.f == r3.X) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0139, code lost:
    
        if (r6.a == null) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015e  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        TextView textView;
        int i2;
        int i3;
        srf srfVar;
        int i4;
        long j;
        Object obj;
        ibd ibdVar;
        String str;
        poa poaVar;
        jbd jbdVar;
        byte b = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                sma smaVar = (sma) obj2;
                int i5 = rc9Var.f;
                if (i5 == 0) {
                    ((nma) rc9Var.a).setDialog(sma.y0(i - 1));
                    break;
                } else if (i5 == 1 && (textView = smaVar.n1) != null) {
                    textView.setText(rf6.a0("SharingLiveLocationTitle", null, 2131744915, rf6.G(ih6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 1:
                rt rtVar = (rt) rc9Var.a;
                ArrayList arrayList = ((m7b) obj2).c;
                rtVar.b((szc) arrayList.get(i), i != arrayList.size() - 1);
                break;
            case 2:
                aib aibVar = (aib) rc9Var.a;
                bib bibVar = (bib) this.d;
                ArrayList arrayList2 = bibVar.x;
                String str2 = arrayList2 == null ? null : ((yv6) arrayList2.get(i)).a;
                int direction = bibVar.getDirection();
                int i6 = aib.h;
                aibVar.a = str2;
                if (str2 == null || !str2.startsWith("animated_")) {
                    aibVar.setImageDrawable(wx3.f(str2));
                } else {
                    try {
                        long parseLong = Long.parseLong(str2.substring(9));
                        Drawable drawable = aibVar.b;
                        if (!(drawable instanceof en) || ((en) drawable).h() != parseLong) {
                            aibVar.setImageDrawable(en.m(zhf.w0, parseLong, null, aibVar.f.d()));
                        }
                    } catch (Exception unused) {
                        aibVar.setImageDrawable(null);
                    }
                }
                if (aibVar.d != direction) {
                    aibVar.d = direction;
                    aibVar.requestLayout();
                    break;
                }
                break;
            case 3:
                ArrayList arrayList3 = (ArrayList) obj2;
                if (rc9Var.f == 0) {
                    hh3 hh3Var = (hh3) rc9Var.a;
                    hh3Var.w2 = i != arrayList3.size() - 1;
                    hh3Var.setDialog((ch3) arrayList3.get(i));
                    break;
                }
                break;
            case 4:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                int i7 = rc9Var.f;
                View view = rc9Var.a;
                if (i7 != 0) {
                    if (i7 == 1) {
                        hse hseVar = (hse) view;
                        if (i == twoStepVerificationActivity.O) {
                            hseVar.setText(rf6.M0(2131745071, null));
                            break;
                        } else if (i == twoStepVerificationActivity.R) {
                            hseVar.setText(rf6.M0(2131751065, null));
                            break;
                        } else if (i == twoStepVerificationActivity.Y) {
                            int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                            hseVar.setText(rf6.a0("RestorePasswordResetIn", null, 2131745597, max > 86400 ? rf6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? rf6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                            break;
                        }
                    }
                } else {
                    pte pteVar = (pte) view;
                    if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
                        bwe.X(pteVar.getTextView(), ave.k6, null);
                    } else {
                        bwe.X(pteVar.getTextView(), ave.A6, null);
                    }
                    i2 = twoStepVerificationActivity.changePasswordRow;
                    if (i == i2) {
                        pteVar.b(rf6.M0(2131752484, null), true);
                        break;
                    } else if (i == twoStepVerificationActivity.N) {
                        pteVar.b(rf6.M0(2131745072, null), true);
                        break;
                    } else {
                        i3 = twoStepVerificationActivity.turnPasswordOffRow;
                        if (i == i3) {
                            pteVar.b(rf6.M0(2131743355, null), true);
                            break;
                        } else if (i == twoStepVerificationActivity.Q) {
                            pteVar.b(rf6.M0(2131752474, null), false);
                            break;
                        } else if (i == twoStepVerificationActivity.P) {
                            pteVar.b(rf6.M0(2131745038, null), false);
                            break;
                        } else if (i == twoStepVerificationActivity.W) {
                            pteVar.b(rf6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745621, null), false);
                            break;
                        } else if (i == twoStepVerificationActivity.X) {
                            pteVar.b(rf6.M0(2131752514, null), false);
                            break;
                        }
                    }
                }
                break;
            case 5:
                rrf rrfVar = (rrf) rc9Var.a;
                trf trfVar = (trf) obj2;
                qrf qrfVar = (qrf) trfVar.h.get(i);
                rrfVar.a = qrfVar;
                rrfVar.setContentDescription(qrfVar.b);
                rrfVar.setAlpha(1.0f);
                rrfVar.requestLayout();
                if (trfVar.q0 && (srfVar = trfVar.H) != null && srfVar.Q(i)) {
                    r4 = true;
                }
                rrfVar.setReordering(r4);
                break;
            default:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj2;
                ArrayList arrayList4 = wallpapersListActivity.e0;
                int i8 = rc9Var.f;
                View view2 = rc9Var.a;
                if (i8 != 0) {
                    if (i8 != 2) {
                        if (i8 == 3) {
                            hse hseVar2 = (hse) view2;
                            if (i == wallpapersListActivity.f) {
                                hseVar2.setText(rf6.M0(2131745633, null));
                                break;
                            } else if (i == wallpapersListActivity.n) {
                                hseVar2.setText("Upload your own background for the channel.");
                                break;
                            }
                        }
                    } else {
                        i4g i4gVar = (i4g) view2;
                        int i9 = i - wallpapersListActivity.c;
                        byte b2 = wallpapersListActivity.R;
                        int i10 = i9 * b2;
                        i4gVar.d(b2, i10 == 0, i10 / b2 == wallpapersListActivity.d - 1);
                        for (int i11 = 0; i11 < wallpapersListActivity.R; i11++) {
                            int i12 = i10 + i11;
                            Object obj3 = i12 < arrayList4.size() ? arrayList4.get(i12) : null;
                            if (obj3 instanceof mbd) {
                                mbd mbdVar = (mbd) obj3;
                                vue vueVar = ave.I.m0;
                                obj = (wallpapersListActivity.S.equals(mbdVar.slug) && (!wallpapersListActivity.S.equals(mbdVar.slug) || (jbdVar = mbdVar.settings) == null || (wallpapersListActivity.T == ave.a1(jbdVar.background_color) && wallpapersListActivity.U == ave.a1(mbdVar.settings.second_background_color) && wallpapersListActivity.V == ave.a1(mbdVar.settings.third_background_color) && wallpapersListActivity.W == ave.a1(mbdVar.settings.fourth_background_color) && (wallpapersListActivity.U == 0 || wallpapersListActivity.V != 0 || wallpapersListActivity.X == pm.u1(mbdVar.settings.rotation, false) || !mbdVar.pattern || Math.abs(ave.U0(((float) mbdVar.settings.intensity) / 100.0f) - wallpapersListActivity.Y) <= 0.001f)))) ? mbdVar : null;
                                j = mbdVar.id;
                            } else {
                                j = 0;
                                if (obj3 instanceof g5g) {
                                    g5g g5gVar = (g5g) obj3;
                                    if (!"d".equals(g5gVar.a) || (str = wallpapersListActivity.S) == null || !str.equals(g5gVar.a)) {
                                        if (g5gVar.b == wallpapersListActivity.T) {
                                            int i13 = g5gVar.c;
                                            int i14 = wallpapersListActivity.U;
                                            if (i13 == i14) {
                                                if (g5gVar.d == wallpapersListActivity.V) {
                                                    if (g5gVar.e == wallpapersListActivity.W) {
                                                        if (i14 != 0) {
                                                            break;
                                                        }
                                                        if ("c".equals(wallpapersListActivity.S)) {
                                                            break;
                                                        }
                                                        if (!"c".equals(wallpapersListActivity.S)) {
                                                            if (TextUtils.equals(wallpapersListActivity.S, g5gVar.a)) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        obj = null;
                                        ibdVar = g5gVar.k;
                                        if (ibdVar != null) {
                                            j = ibdVar.id;
                                        }
                                    }
                                    obj = obj3;
                                    ibdVar = g5gVar.k;
                                    if (ibdVar != null) {
                                    }
                                } else {
                                    obj = ((obj3 instanceof h5g) && wallpapersListActivity.S.equals(((h5g) obj3).a)) ? obj3 : null;
                                }
                            }
                            i4gVar.e(obj3, wallpapersListActivity.r ? 1 : 0, i11, obj);
                            poaVar = ((e) wallpapersListActivity).simpleActionBar;
                            if (poaVar.M()) {
                                i4gVar.c(i11, wallpapersListActivity.i0.indexOfKey(j) >= 0, !wallpapersListActivity.j0);
                            } else {
                                i4gVar.c(i11, false, !wallpapersListActivity.j0);
                            }
                        }
                        break;
                    }
                } else {
                    rre rreVar = (rre) view2;
                    i4 = wallpapersListActivity.uploadImageRow;
                    if (i == i4) {
                        rreVar.o(R.drawable.msg_photos, rf6.M0(2131745179, null), true);
                        break;
                    } else if (i == wallpapersListActivity.b) {
                        rreVar.o(R.drawable.msg_palette, rf6.M0(2131745061, null), false);
                        break;
                    } else if (i == wallpapersListActivity.e) {
                        rreVar.k(rf6.M0(2131745636, null), false);
                        break;
                    } else if (i == wallpapersListActivity.h) {
                        rreVar.o(R.drawable.msg_background, "Choose from gallery", false);
                        rreVar.j(10);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        FrameLayout nmaVar;
        View pteVar;
        View rreVar;
        byte b = this.c;
        byte b2 = 1;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                sma smaVar = (sma) obj;
                if (i != 0) {
                    nmaVar = new yi8(context, (byte) 13);
                    nmaVar.setWillNotDraw(false);
                    TextView textView = new TextView(context);
                    smaVar.n1 = textView;
                    bwe.X(textView, ave.D5, smaVar.K0);
                    smaVar.n1.setTextSize(1, 14.0f);
                    smaVar.n1.setGravity(17);
                    smaVar.n1.setPadding(0, 0, 0, pm.M(8.0f));
                    nmaVar.addView(smaVar.n1, g2i.c(40.0f, -1));
                } else {
                    nmaVar = new nma(54, smaVar.K0, context, false);
                }
                return new bb9(nmaVar);
            case 1:
                rt rtVar = new rt((Activity) obj2, false);
                rtVar.setLayoutParams(new dc9(-1, pm.M(82.0f)));
                return new bb9(rtVar);
            case 2:
                return new bb9(new aib((bib) obj, ((bib) obj2).getContext()));
            case 3:
                Context context2 = (Context) obj2;
                View hh3Var = i == 0 ? new hh3(context2, false) : new fe6(context2);
                hh3Var.setLayoutParams(new dc9(-1, -2));
                return new bb9(hh3Var);
            case 4:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                Context context3 = (Context) obj2;
                if (i == 0) {
                    pteVar = new pte(context3);
                } else if (i == 2) {
                    pteVar = twoStepVerificationActivity.d;
                    pm.F2(pteVar);
                } else if (i != 3) {
                    pteVar = i != 4 ? new hse(context3) : new iga(context3, (dd8) null);
                } else {
                    pteVar = twoStepVerificationActivity.n;
                    pm.F2(pteVar);
                }
                bb9 bb9Var = new bb9(pteVar);
                if (i == 2 || i == 3) {
                    bb9Var.q(false);
                }
                return bb9Var;
            case 5:
                return new bb9(new rrf((trf) obj, (Context) obj2));
            default:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    rreVar = new rre(context4);
                } else if (i != 3) {
                    rreVar = new p22(this, context4, b2);
                    rreVar.setTag(-33024);
                } else {
                    rreVar = new hse(context4);
                }
                return new bb9(rreVar);
        }
    }

    public /* synthetic */ qma(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }
}

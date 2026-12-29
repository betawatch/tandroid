// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sv8 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c6
    public final void b(int i) {
        e09 e09Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        ule uleVar;
        File file;
        String b;
        int i4;
        lr5 lr5Var;
        byte b2 = this.a;
        byte b3 = 3;
        byte b4 = 4;
        c6 c6Var = null;
        byte b5 = 2;
        final byte b6 = 0;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
                if (i == -1) {
                    ((PremiumPreviewFragment) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        privacyControlActivity.R0();
                        break;
                    }
                } else if (privacyControlActivity.H0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((xx8) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                if (i == -1) {
                    ((cy8) obj).a(false, false);
                    break;
                }
                break;
            case 5:
                if (i == -1) {
                    ((flf) obj).a(false, false);
                    break;
                }
                break;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        e09 e09Var2 = profileActivity.R;
                        if (e09Var2 == null || !e09Var2.E(true)) {
                            if (!profileActivity.M0 && (e09Var = profileActivity.R) != null && e09Var.v0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new ba9(bundle));
                                break;
                            }
                        }
                    } else {
                        aVar = ((e) profileActivity).actionBar;
                        if (aVar != null) {
                            aVar2 = ((e) profileActivity).actionBar;
                            c6Var = aVar2.getActionBarMenuOnItemClick();
                        }
                        if (c6Var != null) {
                            c6Var.b(i);
                            break;
                        }
                    }
                } else {
                    e09 e09Var3 = profileActivity.R;
                    if (e09Var3 != null) {
                        eqa eqaVar = e09Var3.O;
                        if (eqaVar != null && eqaVar.h()) {
                            eqaVar.j();
                        }
                        gqa gqaVar = e09Var3.P;
                        if (gqaVar != null && gqaVar.f) {
                            e09Var3.x1(true);
                            break;
                        }
                    }
                }
                break;
            case 7:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                w79 w79Var = (w79) obj;
                boolean z2 = w79Var.M;
                zoa zoaVar = w79Var.N;
                if (i != -1) {
                    if (i == 1 && w79Var.getParentActivity() != null) {
                        ld6 a = r79.a();
                        a.o(w79Var.w);
                        String obj2 = w79Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = w79Var.w == 3 ? 0 : Utilities.A(w79Var.a[1].getText().toString()).intValue();
                        String obj3 = w79Var.w == 1 ? w79Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = w79Var.w == 1 ? w79Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = w79Var.w != 1 ? w79Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        zoaVar.a = a.c();
                        SharedPreferences g1 = mk7.g1();
                        SharedPreferences.Editor edit = g1.edit();
                        if (z2) {
                            apa.a(zoaVar);
                            apa.x1 = zoaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = g1.getBoolean("proxy_enabled", false);
                            apa.A();
                        }
                        if (z2 || apa.x1 == zoaVar) {
                            zoaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, zoaVar.a);
                        }
                        edit.commit();
                        ex7.e().k(ex7.J4, new Object[0]);
                        w79Var.finishFragment();
                        break;
                    }
                } else {
                    w79Var.finishFragment();
                    break;
                }
                break;
            case 9:
                fb9 fb9Var = (fb9) obj;
                ArrayList arrayList = fb9Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fb9Var.getResourceProvider(), fb9Var.getParentActivity());
                            String G = fj6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = G;
                            zeVar.X = fj6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(fj6.M0(2131745852, null), new o79((Object) this, (byte) (1 == true ? 1 : 0)));
                            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                            fb9Var.showDialog(zeVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) fb9Var).currentAccount;
                        ib9 c = jb9.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = fb9Var.getParentActivity();
                            i3 = ((e) fb9Var).currentAccount;
                            uleVar = ((e) fb9Var).resourceProvider;
                            fb9.p0(parentActivity, i3, null, c, uleVar, new fs0(this, intValue, b4));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    fb9Var.m0();
                    break;
                } else {
                    fb9Var.finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((re9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((hn9) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((zn9) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((jz9) obj).finishFragment();
                    break;
                }
                break;
            case 14:
                final d1a d1aVar = (d1a) obj;
                oe2 oe2Var = d1aVar.c;
                d1aVar.j();
                if (i != -1) {
                    if (i != 1) {
                        if (i != 9) {
                            if (i != 10) {
                                if (i != 11) {
                                    if (i == 12) {
                                        AlertDialog$Builder c2 = d1aVar.c();
                                        ze zeVar2 = c2.a;
                                        boolean W = qe2.W(d1aVar.d);
                                        zeVar2.V = fj6.M0(W ? 2131742892 : 2131742791, null);
                                        zeVar2.X = fj6.M0(W ? 2131742893 : 2131742792, null);
                                        c2.j(fj6.M0(2131742793, null), new t0a(d1aVar));
                                        c2.g(fj6.M0(2131752532, null), null);
                                        d1a.o(zeVar2);
                                        View d = zeVar2.d(-1);
                                        if (d instanceof TextView) {
                                            ((TextView) d).setTextColor(yle.v0(null, yle.eh, false));
                                            break;
                                        }
                                    }
                                } else {
                                    AlertDialog$Builder c3 = d1aVar.c();
                                    ze zeVar3 = c3.a;
                                    if (!oe2Var.w) {
                                        zeVar3.V = fj6.M0(2131742736, null);
                                        zeVar3.X = fj6.M0(2131742738, null);
                                        final EditTextBoldCursor d2 = d1aVar.d(c3, fj6.M0(2131742753, null));
                                        c3.j(fj6.M0(2131744335, null), new re() { // from class: s0a
                                            @Override // re
                                            public final void u(ze zeVar4, int i5) {
                                                byte b7 = b6;
                                                EditTextBoldCursor editTextBoldCursor = d2;
                                                d1a d1aVar2 = d1aVar;
                                                switch (b7) {
                                                    case 0:
                                                        nm.x1(editTextBoldCursor);
                                                        d1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                                                        d1aVar2.M.j(100, 0L, null);
                                                        if (VoIPService.getSharedInstance() != null) {
                                                            VoIPService.getSharedInstance().playStartRecordSound();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        nm.x1(editTextBoldCursor);
                                                        d1aVar2.c.z(editTextBoldCursor.getText().toString());
                                                        break;
                                                }
                                            }
                                        });
                                        c3.g(fj6.M0(2131752532, null), new yi4(d2, b3));
                                        zeVar3.setOnShowListener(new aj4(d2, b5));
                                        d2.setOnEditorActionListener(new u0a(zeVar3, b6));
                                        d1a.o(zeVar3);
                                        break;
                                    } else {
                                        boolean z3 = oe2Var.b.record_video_active;
                                        zeVar3.V = fj6.M0(2131742731, null);
                                        zeVar3.X = fj6.M0(qe2.W(d1aVar.d) ? 2131742864 : 2131742732, null);
                                        c3.j(fj6.M0(2131744261, null), new k61(d1aVar, z3, (byte) 13));
                                        c3.g(fj6.M0(2131752532, null), null);
                                        d1a.o(zeVar3);
                                        break;
                                    }
                                }
                            } else {
                                AlertDialog$Builder c4 = d1aVar.c();
                                ze zeVar4 = c4.a;
                                zeVar4.V = fj6.M0(qe2.W(d1aVar.d) ? 2131742863 : 2131742730, null);
                                bxb bxbVar = d1aVar.d;
                                final EditTextBoldCursor d3 = d1aVar.d(c4, bxbVar != null ? bxbVar.title : "");
                                d3.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
                                if (!TextUtils.isEmpty(oe2Var.b.title)) {
                                    d3.setText(oe2Var.b.title);
                                    d3.setSelection(d3.length());
                                }
                                String M0 = fj6.M0(2131745475, null);
                                final char c5 = 1 == true ? 1 : 0;
                                c4.j(M0, new re() { // from class: s0a
                                    @Override // re
                                    public final void u(ze zeVar42, int i5) {
                                        byte b7 = c5;
                                        EditTextBoldCursor editTextBoldCursor = d3;
                                        d1a d1aVar2 = d1aVar;
                                        switch (b7) {
                                            case 0:
                                                nm.x1(editTextBoldCursor);
                                                d1aVar2.c.C(2, editTextBoldCursor.getText().toString());
                                                d1aVar2.M.j(100, 0L, null);
                                                if (VoIPService.getSharedInstance() != null) {
                                                    VoIPService.getSharedInstance().playStartRecordSound();
                                                    break;
                                                }
                                                break;
                                            default:
                                                nm.x1(editTextBoldCursor);
                                                d1aVar2.c.z(editTextBoldCursor.getText().toString());
                                                break;
                                        }
                                    }
                                });
                                c4.g(fj6.M0(2131752532, null), new yi4(d3, b4));
                                zeVar4.setOnShowListener(new aj4(d3, b5));
                                d3.setOnEditorActionListener(new u0a(zeVar4, b6));
                                d1a.o(zeVar4);
                                break;
                            }
                        } else {
                            d1aVar.f();
                            break;
                        }
                    } else {
                        h1a.f(d1aVar.a);
                        break;
                    }
                } else {
                    d1aVar.onBackPressed();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                ula ulaVar = (ula) obj;
                if (i != -1) {
                    if (i == 2) {
                        ulaVar.s0(new np6(null));
                        break;
                    }
                } else if (!ulaVar.R) {
                    ulaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", ulaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    ulaVar.presentFragment(new ba9(bundle2));
                    break;
                }
                break;
            case 19:
                ((noa) obj).onBackPressed();
                break;
            case 20:
                if (i == -1) {
                    ((sbb) obj).finishFragment();
                    break;
                }
                break;
            case 21:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.w0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((npb) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                ooe ooeVar = (ooe) obj;
                if (i != -1) {
                    if (i >= 1 && i <= 3) {
                        ooeVar.l1(i, true);
                        break;
                    } else if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i == 7) {
                                    Object obj6 = ooeVar.G1;
                                    if ((obj6 instanceof nxf) && (file = ((nxf) obj6).e) != null) {
                                        bw6 bw6Var = new bw6(0, file.getAbsolutePath(), 0, false, 0, 0);
                                        bw6Var.b = false;
                                        bw6Var.c = null;
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(bw6Var);
                                        PhotoViewer.s0().U1(ooeVar.getParentActivity(), null, null);
                                        PhotoViewer.s0().p1(arrayList2, 0, 3, false, new eoe(this, bw6Var), null);
                                        break;
                                    }
                                }
                            } else {
                                if (apa.Q <= 3) {
                                    apa.Q = 10;
                                    SharedPreferences.Editor edit2 = mk7.g1().edit();
                                    int i5 = apa.Q + 1;
                                    apa.Q = i5;
                                    edit2.putInt("dayNightWallpaperSwitchHint", i5);
                                    edit2.apply();
                                }
                                boolean a2 = ooeVar.u1.a();
                                hoe hoeVar = ooeVar.u1;
                                if (hoeVar != null) {
                                    if (!hoeVar.p()) {
                                        ooeVar.u1();
                                        break;
                                    } else {
                                        ooeVar.u1.t(true);
                                        ic9 ic9Var = ooeVar.S1;
                                        ic9Var.h = true;
                                        if (a2) {
                                            ic9Var.L(0);
                                        } else {
                                            ic9Var.L(36);
                                        }
                                        ooeVar.S1.start();
                                        if (ooeVar.R1) {
                                            hoe hoeVar2 = ooeVar.u1;
                                            if (hoeVar2 == null || !hoeVar2.a()) {
                                                ooeVar.W1.a(0.0f);
                                            } else {
                                                ooeVar.W1.setVisibility(0);
                                                ooeVar.W1.a(ooeVar.s1);
                                            }
                                            ValueAnimator valueAnimator = ooeVar.U1;
                                            if (valueAnimator != null) {
                                                valueAnimator.removeAllListeners();
                                                ooeVar.U1.cancel();
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(ooeVar.t1, ooeVar.u1.a() ? 1.0f : 0.0f);
                                            ooeVar.U1 = ofFloat;
                                            ofFloat.addUpdateListener(new jib(this, (byte) 8));
                                            ooeVar.U1.addListener(new eza(this, (byte) 15));
                                            ooeVar.U1.setDuration(250L);
                                            ooeVar.U1.setInterpolator(i63.f);
                                            ooeVar.U1.start();
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (ooeVar.getParentActivity() != null) {
                            StringBuilder sb = new StringBuilder();
                            if (ooeVar.K1) {
                                sb.append("blur");
                            }
                            if (ooeVar.J1) {
                                if (sb.length() > 0) {
                                    sb.append("+");
                                }
                                sb.append("motion");
                            }
                            Object obj7 = ooeVar.G1;
                            if (!(obj7 instanceof q4d)) {
                                if (!(obj7 instanceof mxf)) {
                                    boolean z4 = z21.a;
                                    break;
                                } else {
                                    q4d q4dVar = ooeVar.b1;
                                    mxf mxfVar = new mxf(q4dVar != null ? q4dVar.slug : "c", ooeVar.e1, ooeVar.g1, ooeVar.h1, ooeVar.i1, ooeVar.m1, ooeVar.q1, ooeVar.J1);
                                    mxfVar.g = q4dVar;
                                    b = mxfVar.b();
                                }
                            } else {
                                StringBuilder sb2 = new StringBuilder("https://");
                                i4 = ((e) ooeVar).currentAccount;
                                sb2.append(mk7.w1(i4).S2);
                                sb2.append("/bg/");
                                sb2.append(((q4d) obj7).slug);
                                b = sb2.toString();
                                if (sb.length() > 0) {
                                    StringBuilder l = h50.l(b, "?mode=");
                                    l.append(sb.toString());
                                    b = l.toString();
                                }
                            }
                            ooeVar.showDialog(new doe(this, ooeVar.getParentActivity(), b, b));
                            break;
                        }
                    } else {
                        if (ooeVar.x) {
                            yle.u1(false);
                        }
                        wle wleVar = ooeVar.w;
                        q4d q4dVar2 = ooeVar.b1;
                        wleVar.o = q4dVar2 != null ? q4dVar2.slug : "";
                        wleVar.p = ooeVar.q1;
                        wleVar.q = ooeVar.J1;
                        if (((int) wleVar.j) == 0) {
                            wleVar.j = 4294967296L;
                        }
                        if (((int) wleVar.k) == 0) {
                            wleVar.k = 4294967296L;
                        }
                        if (((int) wleVar.l) == 0) {
                            wleVar.l = 4294967296L;
                        }
                        if (((int) wleVar.m) == 0) {
                            wleVar.m = 4294967296L;
                        }
                        ooeVar.j1();
                        ex7.e().n(ooeVar, ex7.n4);
                        yle.y1(ooeVar.j0, true, false, false, true, false);
                        yle.o();
                        ex7.e().k(ex7.C4, ooeVar.j0, Boolean.valueOf(ooeVar.k0), null, -1);
                        ooeVar.finishFragment();
                        break;
                    }
                } else if (ooeVar.Z0(true)) {
                    ooeVar.X0(false);
                    break;
                }
                break;
            case 24:
                yoe yoeVar = (yoe) obj;
                if (i != -1) {
                    if (i == 1) {
                        yoeVar.m0();
                        break;
                    }
                } else {
                    yoeVar.finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((cre) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((eve) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((dye) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        twoStepVerificationActivity.G0();
                        break;
                    }
                } else if (twoStepVerificationActivity.b0 < 0) {
                    twoStepVerificationActivity.finishFragment();
                    break;
                } else {
                    twoStepVerificationActivity.K0();
                    break;
                }
                break;
            default:
                i6f i6fVar = (i6f) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(i6fVar.getParentActivity());
                            j6d j6dVar = i6fVar.X;
                            String M02 = (j6dVar == null || !j6dVar.has_password) ? fj6.M0(2131752521, null) : fj6.M0(2131752529, null);
                            String M03 = fj6.M0(2131752528, null);
                            String M04 = fj6.M0(2131754946, null);
                            ze zeVar5 = alertDialog$Builder2.a;
                            zeVar5.X = M02;
                            zeVar5.V = M03;
                            alertDialog$Builder2.j(M04, new tlb((Object) this, (byte) 18));
                            alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                            i6fVar.showDialog(zeVar5);
                            TextView textView = (TextView) zeVar5.d(-1);
                            if (textView != null) {
                                ane.X(textView, yle.k7, null);
                                break;
                            }
                        }
                    } else {
                        i6fVar.K0();
                        break;
                    }
                } else {
                    if (i6fVar.M >= 0) {
                        lr5Var = ((e) i6fVar).parentLayout;
                        if (lr5Var.getFragmentStack().size() == 1) {
                            i6fVar.P0();
                            break;
                        }
                    }
                    i6fVar.finishFragment();
                    break;
                }
                break;
        }
    }
}

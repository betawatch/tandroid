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
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uv8 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uv8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c6
    public final void b(int i) {
        my8 my8Var;
        a aVar;
        a aVar2;
        int i2;
        int i3;
        wie wieVar;
        File file;
        String b;
        int i4;
        jr5 jr5Var;
        byte b2 = this.a;
        byte b3 = 13;
        byte b4 = 3;
        byte b5 = 4;
        c6 c6Var = null;
        byte b6 = 2;
        final byte b7 = 0;
        boolean z = true;
        Object obj = this.b;
        switch (b2) {
            case 0:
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
            case 1:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((gw8) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((lw8) obj).a(false, false);
                    break;
                }
                break;
            case 4:
                if (i == -1) {
                    ((hhf) obj).a(false, false);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                if (i != 1592593678) {
                    if (i == -1) {
                        my8 my8Var2 = profileActivity.R;
                        if (my8Var2 == null || !my8Var2.E(true)) {
                            if (!profileActivity.M0 && (my8Var = profileActivity.R) != null && my8Var.v0()) {
                                profileActivity.onBackPressed(true);
                                break;
                            } else if (!profileActivity.M0) {
                                profileActivity.finishFragment();
                                break;
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", profileActivity.i1);
                                bundle.putLong("user_id", profileActivity.h1);
                                profileActivity.presentFragment(new i89(bundle));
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
                    my8 my8Var3 = profileActivity.R;
                    if (my8Var3 != null) {
                        loa loaVar = my8Var3.O;
                        if (loaVar != null && loaVar.h()) {
                            loaVar.j();
                        }
                        noa noaVar = my8Var3.P;
                        if (noaVar != null && noaVar.f) {
                            my8Var3.x1(true);
                            break;
                        }
                    }
                }
                break;
            case 6:
                if (i == -1) {
                    ((ProxyListActivity) obj).finishFragment();
                    break;
                }
                break;
            case 7:
                d69 d69Var = (d69) obj;
                boolean z2 = d69Var.M;
                ena enaVar = d69Var.N;
                if (i != -1) {
                    if (i == 1 && d69Var.getParentActivity() != null) {
                        hd6 a = y59.a();
                        a.o(d69Var.w);
                        String obj2 = d69Var.a[0].getText().toString();
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        a.b = d69Var.w == 3 ? 0 : Utilities.A(d69Var.a[1].getText().toString()).intValue();
                        String obj3 = d69Var.w == 1 ? d69Var.a[2].getText().toString() : "";
                        if (obj3 == null) {
                            obj3 = "";
                        }
                        a.d = obj3;
                        String obj4 = d69Var.w == 1 ? d69Var.a[3].getText().toString() : "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        a.e = obj4;
                        String obj5 = d69Var.w != 1 ? d69Var.a[4].getText().toString() : "";
                        a.f = obj5 != null ? obj5 : "";
                        enaVar.a = a.c();
                        SharedPreferences g1 = gj7.g1();
                        SharedPreferences.Editor edit = g1.edit();
                        if (z2) {
                            fna.a(enaVar);
                            fna.x1 = enaVar;
                            edit.putBoolean("proxy_enabled", true);
                        } else {
                            z = g1.getBoolean("proxy_enabled", false);
                            fna.A();
                        }
                        if (z2 || fna.x1 == enaVar) {
                            enaVar.a.i(edit);
                            ConnectionsManager.setProxySettings(z, enaVar.a);
                        }
                        edit.commit();
                        yv7.e().k(yv7.J4, new Object[0]);
                        d69Var.finishFragment();
                        break;
                    }
                } else {
                    d69Var.finishFragment();
                    break;
                }
                break;
            case 8:
                m99 m99Var = (m99) obj;
                ArrayList arrayList = m99Var.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, m99Var.getResourceProvider(), m99Var.getParentActivity());
                            String G = ki6.G(arrayList.size(), "BusinessRepliesDeleteTitle", new Object[0]);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = G;
                            zeVar.X = ki6.G(arrayList.size(), "BusinessRepliesDeleteMessage", new Object[0]);
                            alertDialog$Builder.j(ki6.M0(2131745885, null), new e58(this, (byte) 27));
                            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                            m99Var.showDialog(zeVar);
                            break;
                        }
                    } else if (arrayList.size() == 1) {
                        int intValue = ((Integer) arrayList.get(0)).intValue();
                        i2 = ((e) m99Var).currentAccount;
                        p99 c = q99.f(i2).c(intValue);
                        if (c != null) {
                            Activity parentActivity = m99Var.getParentActivity();
                            i3 = ((e) m99Var).currentAccount;
                            wieVar = ((e) m99Var).resourceProvider;
                            m99.p0(parentActivity, i3, null, c, wieVar, new fs0(this, intValue, b5));
                            break;
                        }
                    }
                } else if (!arrayList.isEmpty()) {
                    m99Var.m0();
                    break;
                } else {
                    m99Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((zc9) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((ol9) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((gm9) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((px9) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                final kz9 kz9Var = (kz9) obj;
                ne2 ne2Var = kz9Var.c;
                kz9Var.j();
                if (i != -1) {
                    if (i != 1) {
                        if (i != 9) {
                            if (i != 10) {
                                if (i != 11) {
                                    if (i == 12) {
                                        AlertDialog$Builder c2 = kz9Var.c();
                                        ze zeVar2 = c2.a;
                                        boolean W = pe2.W(kz9Var.d);
                                        zeVar2.V = ki6.M0(W ? 2131742927 : 2131742826, null);
                                        zeVar2.X = ki6.M0(W ? 2131742928 : 2131742827, null);
                                        c2.j(ki6.M0(2131742828, null), new az9(kz9Var));
                                        c2.g(ki6.M0(2131752532, null), null);
                                        kz9.o(zeVar2);
                                        View d = zeVar2.d(-1);
                                        if (d instanceof TextView) {
                                            ((TextView) d).setTextColor(aje.v0(null, aje.eh, false));
                                            break;
                                        }
                                    }
                                } else {
                                    AlertDialog$Builder c3 = kz9Var.c();
                                    ze zeVar3 = c3.a;
                                    if (!ne2Var.w) {
                                        zeVar3.V = ki6.M0(2131742771, null);
                                        zeVar3.X = ki6.M0(2131742773, null);
                                        final EditTextBoldCursor d2 = kz9Var.d(c3, ki6.M0(2131742788, null));
                                        c3.j(ki6.M0(2131744368, null), new re() { // from class: zy9
                                            @Override // re
                                            public final void u(ze zeVar4, int i5) {
                                                byte b8 = b7;
                                                EditTextBoldCursor editTextBoldCursor = d2;
                                                kz9 kz9Var2 = kz9Var;
                                                switch (b8) {
                                                    case 0:
                                                        nm.x1(editTextBoldCursor);
                                                        kz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                                        kz9Var2.M.j(100, 0L, null);
                                                        if (VoIPService.getSharedInstance() != null) {
                                                            VoIPService.getSharedInstance().playStartRecordSound();
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        nm.x1(editTextBoldCursor);
                                                        kz9Var2.c.z(editTextBoldCursor.getText().toString());
                                                        break;
                                                }
                                            }
                                        });
                                        c3.g(ki6.M0(2131752532, null), new xi4(d2, b4));
                                        zeVar3.setOnShowListener(new zi4(d2, b6));
                                        d2.setOnEditorActionListener(new bz9(zeVar3, b7));
                                        kz9.o(zeVar3);
                                        break;
                                    } else {
                                        boolean z3 = ne2Var.b.record_video_active;
                                        zeVar3.V = ki6.M0(2131742766, null);
                                        zeVar3.X = ki6.M0(pe2.W(kz9Var.d) ? 2131742899 : 2131742767, null);
                                        c3.j(ki6.M0(2131744294, null), new j61(kz9Var, z3, b3));
                                        c3.g(ki6.M0(2131752532, null), null);
                                        kz9.o(zeVar3);
                                        break;
                                    }
                                }
                            } else {
                                AlertDialog$Builder c4 = kz9Var.c();
                                ze zeVar4 = c4.a;
                                zeVar4.V = ki6.M0(pe2.W(kz9Var.d) ? 2131742898 : 2131742765, null);
                                tub tubVar = kz9Var.d;
                                final EditTextBoldCursor d3 = kz9Var.d(c4, tubVar != null ? tubVar.title : "");
                                d3.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
                                if (!TextUtils.isEmpty(ne2Var.b.title)) {
                                    d3.setText(ne2Var.b.title);
                                    d3.setSelection(d3.length());
                                }
                                String M0 = ki6.M0(2131745508, null);
                                final char c5 = 1 == true ? 1 : 0;
                                c4.j(M0, new re() { // from class: zy9
                                    @Override // re
                                    public final void u(ze zeVar42, int i5) {
                                        byte b8 = c5;
                                        EditTextBoldCursor editTextBoldCursor = d3;
                                        kz9 kz9Var2 = kz9Var;
                                        switch (b8) {
                                            case 0:
                                                nm.x1(editTextBoldCursor);
                                                kz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                                                kz9Var2.M.j(100, 0L, null);
                                                if (VoIPService.getSharedInstance() != null) {
                                                    VoIPService.getSharedInstance().playStartRecordSound();
                                                    break;
                                                }
                                                break;
                                            default:
                                                nm.x1(editTextBoldCursor);
                                                kz9Var2.c.z(editTextBoldCursor.getText().toString());
                                                break;
                                        }
                                    }
                                });
                                c4.g(ki6.M0(2131752532, null), new xi4(d3, b5));
                                zeVar4.setOnShowListener(new zi4(d3, b6));
                                d3.setOnEditorActionListener(new bz9(zeVar4, b7));
                                kz9.o(zeVar4);
                                break;
                            }
                        } else {
                            kz9Var.f();
                            break;
                        }
                    } else {
                        oz9.f(kz9Var.a);
                        break;
                    }
                } else {
                    kz9Var.onBackPressed();
                    break;
                }
                break;
            case 14:
                if (i == -1) {
                    ((SaveToGallerySettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((SecretMediaViewer) obj).c(true, false);
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((SessionsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 17:
                zja zjaVar = (zja) obj;
                if (i != -1) {
                    if (i == 2) {
                        zjaVar.s0(new so6(null));
                        break;
                    }
                } else if (!zjaVar.R) {
                    zjaVar.finishFragment();
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", zjaVar.getUserConfig().e());
                    bundle2.putBoolean("immediate", true);
                    zjaVar.presentFragment(new i89(bundle2));
                    break;
                }
                break;
            case 18:
                ((rma) obj).onBackPressed();
                break;
            case 19:
                if (i == -1) {
                    ((z9b) obj).finishFragment();
                    break;
                }
                break;
            case 20:
                StickersActivity stickersActivity = (StickersActivity) obj;
                if (i != -1) {
                    stickersActivity.w0(i);
                    break;
                } else if (stickersActivity.onBackPressed(true)) {
                    stickersActivity.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((fnb) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                ple pleVar = (ple) obj;
                if (i != -1) {
                    if (i >= 1 && i <= 3) {
                        pleVar.l1(i, true);
                        break;
                    } else if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i == 7) {
                                    Object obj6 = pleVar.G1;
                                    if ((obj6 instanceof rtf) && (file = ((rtf) obj6).e) != null) {
                                        uu6 uu6Var = new uu6(0, file.getAbsolutePath(), 0, false, 0, 0);
                                        uu6Var.b = false;
                                        uu6Var.c = null;
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add(uu6Var);
                                        PhotoViewer.s0().U1(pleVar.getParentActivity(), null, null);
                                        PhotoViewer.s0().p1(arrayList2, 0, 3, false, new fle(this, uu6Var), null);
                                        break;
                                    }
                                }
                            } else {
                                if (fna.Q <= 3) {
                                    fna.Q = 10;
                                    SharedPreferences.Editor edit2 = gj7.g1().edit();
                                    int i5 = fna.Q + 1;
                                    fna.Q = i5;
                                    edit2.putInt("dayNightWallpaperSwitchHint", i5);
                                    edit2.apply();
                                }
                                boolean a2 = pleVar.u1.a();
                                ile ileVar = pleVar.u1;
                                if (ileVar != null) {
                                    if (!ileVar.p()) {
                                        pleVar.t1();
                                        break;
                                    } else {
                                        pleVar.u1.t(true);
                                        pa9 pa9Var = pleVar.S1;
                                        pa9Var.h = true;
                                        if (a2) {
                                            pa9Var.L(0);
                                        } else {
                                            pa9Var.L(36);
                                        }
                                        pleVar.S1.start();
                                        if (pleVar.R1) {
                                            ile ileVar2 = pleVar.u1;
                                            if (ileVar2 == null || !ileVar2.a()) {
                                                pleVar.W1.a(0.0f);
                                            } else {
                                                pleVar.W1.setVisibility(0);
                                                pleVar.W1.a(pleVar.s1);
                                            }
                                            ValueAnimator valueAnimator = pleVar.U1;
                                            if (valueAnimator != null) {
                                                valueAnimator.removeAllListeners();
                                                pleVar.U1.cancel();
                                            }
                                            ValueAnimator ofFloat = ValueAnimator.ofFloat(pleVar.t1, pleVar.u1.a() ? 1.0f : 0.0f);
                                            pleVar.U1 = ofFloat;
                                            ofFloat.addUpdateListener(new ogb(this, (byte) 8));
                                            pleVar.U1.addListener(new jxa(this, (byte) 15));
                                            pleVar.U1.setDuration(250L);
                                            pleVar.U1.setInterpolator(h63.f);
                                            pleVar.U1.start();
                                            break;
                                        }
                                    }
                                }
                            }
                        } else if (pleVar.getParentActivity() != null) {
                            StringBuilder sb = new StringBuilder();
                            if (pleVar.K1) {
                                sb.append("blur");
                            }
                            if (pleVar.J1) {
                                if (sb.length() > 0) {
                                    sb.append("+");
                                }
                                sb.append("motion");
                            }
                            Object obj7 = pleVar.G1;
                            if (!(obj7 instanceof w1d)) {
                                if (!(obj7 instanceof qtf)) {
                                    boolean z4 = y21.a;
                                    break;
                                } else {
                                    w1d w1dVar = pleVar.b1;
                                    qtf qtfVar = new qtf(w1dVar != null ? w1dVar.slug : "c", pleVar.e1, pleVar.g1, pleVar.h1, pleVar.i1, pleVar.m1, pleVar.q1, pleVar.J1);
                                    qtfVar.g = w1dVar;
                                    b = qtfVar.b();
                                }
                            } else {
                                StringBuilder sb2 = new StringBuilder("https://");
                                i4 = ((e) pleVar).currentAccount;
                                sb2.append(gj7.w1(i4).S2);
                                sb2.append("/bg/");
                                sb2.append(((w1d) obj7).slug);
                                b = sb2.toString();
                                if (sb.length() > 0) {
                                    StringBuilder l = h50.l(b, "?mode=");
                                    l.append(sb.toString());
                                    b = l.toString();
                                }
                            }
                            pleVar.showDialog(new ele(this, pleVar.getParentActivity(), b, b));
                            break;
                        }
                    } else {
                        if (pleVar.x) {
                            aje.u1(false);
                        }
                        yie yieVar = pleVar.w;
                        w1d w1dVar2 = pleVar.b1;
                        yieVar.o = w1dVar2 != null ? w1dVar2.slug : "";
                        yieVar.p = pleVar.q1;
                        yieVar.q = pleVar.J1;
                        if (((int) yieVar.j) == 0) {
                            yieVar.j = 4294967296L;
                        }
                        if (((int) yieVar.k) == 0) {
                            yieVar.k = 4294967296L;
                        }
                        if (((int) yieVar.l) == 0) {
                            yieVar.l = 4294967296L;
                        }
                        if (((int) yieVar.m) == 0) {
                            yieVar.m = 4294967296L;
                        }
                        pleVar.j1();
                        yv7.e().n(pleVar, yv7.n4);
                        aje.y1(pleVar.j0, true, false, false, true, false);
                        aje.o();
                        yv7.e().k(yv7.C4, pleVar.j0, Boolean.valueOf(pleVar.k0), null, -1);
                        pleVar.finishFragment();
                        break;
                    }
                } else if (pleVar.Z0(true)) {
                    pleVar.X0(false);
                    break;
                }
                break;
            case 23:
                zle zleVar = (zle) obj;
                if (i != -1) {
                    if (i == 1) {
                        zleVar.m0();
                        break;
                    }
                } else {
                    zleVar.finishFragment();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((boe) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((dse) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ave) obj).finishFragment();
                    break;
                }
                break;
            case 27:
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
            case 28:
                q2f q2fVar = (q2f) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 1) {
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q2fVar.getParentActivity());
                            p3d p3dVar = q2fVar.X;
                            String M02 = (p3dVar == null || !p3dVar.has_password) ? ki6.M0(2131752521, null) : ki6.M0(2131752529, null);
                            String M03 = ki6.M0(2131752528, null);
                            String M04 = ki6.M0(2131754946, null);
                            ze zeVar5 = alertDialog$Builder2.a;
                            zeVar5.X = M02;
                            zeVar5.V = M03;
                            alertDialog$Builder2.j(M04, new uce(this, b3));
                            alertDialog$Builder2.g(ki6.M0(2131752532, null), null);
                            q2fVar.showDialog(zeVar5);
                            TextView textView = (TextView) zeVar5.d(-1);
                            if (textView != null) {
                                cke.X(textView, aje.k7, null);
                                break;
                            }
                        }
                    } else {
                        q2fVar.K0();
                        break;
                    }
                } else {
                    if (q2fVar.M >= 0) {
                        jr5Var = ((e) q2fVar).parentLayout;
                        if (jr5Var.getFragmentStack().size() == 1) {
                            q2fVar.P0();
                            break;
                        }
                    }
                    q2fVar.finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((q4f) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

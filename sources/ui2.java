// default package

import android.appwidget.AppWidgetManager;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ChatsWidgetProvider;
import org.telegram.messenger.ContactsWidgetProvider;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ui2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ui2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        dxa dxaVar;
        ul3 ul3Var;
        a aVar;
        a aVar2;
        int i2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                wi2 wi2Var = (wi2) obj;
                if (i == -1) {
                    if (wi2Var.onBackPressed(true)) {
                        wi2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    wi2Var.f0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((zp2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((gq2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((rq2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                gr2 gr2Var = ((ar2) obj).n;
                if (i == -1) {
                    if (gr2Var.D1) {
                        gr2Var.dismiss();
                        break;
                    } else {
                        gr2Var.q1.d.g3.O(false);
                        gr2Var.j1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    gr2Var.i1.a(true, true);
                    gr2Var.n0(false);
                    gr2Var.I1 = null;
                    gr2Var.w1.g3.O(true);
                    gr2Var.u1.r.getText().clear();
                    gr2Var.u1.r.requestFocus();
                    bm.I3(gr2Var.u1.r);
                    break;
                }
                break;
            case 5:
                gr2 gr2Var2 = ((br2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", gr2Var2.k1);
                    gr2Var2.p1.presentFragment(new gq2(bundle));
                    gr2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    gr2Var2.h1.a(true, true);
                    gr2Var2.n0(false);
                    TextUtils.isEmpty(gr2Var2.H1);
                    gr2Var2.H1 = null;
                    gr2Var2.v1.h(0L, gr2Var2.k1, 0L, 0L, null, false, null, true);
                    gr2Var2.t1.r.getText().clear();
                    gr2Var2.t1.r.requestFocus();
                    bm.I3(gr2Var2.t1.r);
                    break;
                }
                break;
            case 6:
                gr2 gr2Var3 = ((ar2) obj).n;
                if (i == -1) {
                    gr2Var3.q1.d.g3.O(false);
                    gr2Var3.j1.E(0);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    dxaVar = ((e) contactsActivity).simpleActionBar;
                    if (dxaVar.L()) {
                        contactsActivity.h0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    kp6 kp6Var = contactsActivity.a0;
                    int m = kp6Var.m();
                    de deVar = alertDialog$Builder.a;
                    if (m == 1) {
                        deVar.S = wi6.M0(2131751506, null);
                        deVar.U = wi6.M0(2131751507, null);
                    } else {
                        deVar.S = wi6.G(kp6Var.m(), "DeleteContactsTitle", new Object[0]);
                        deVar.U = wi6.M0(2131751505, null);
                    }
                    alertDialog$Builder.j(wi6.M0(2131751554, null), new uw2(contactsActivity));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), new vw2((byte) 0));
                    deVar.show();
                    deVar.i();
                    break;
                } else if (i == 1) {
                    hqa.I0 = !hqa.I0;
                    SharedPreferences.Editor edit = pk7.e1().edit();
                    edit.putBoolean("sortContactsByName", hqa.I0);
                    edit.apply();
                    contactsActivity.r = hqa.I0;
                    kxa kxaVar = contactsActivity.n;
                    if (kxaVar != null) {
                        bm.P3(kxaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(a73.g).withEndAction(new sw2(contactsActivity, b3));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((y03) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((DataAutoDownloadActivity) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((DataSettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((qb3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((vi3) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                om3 om3Var = (om3) obj;
                ArrayList arrayList = om3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (ul3Var = om3Var.D0) != null) {
                    HashMap hashMap = ul3Var.C0;
                    om3 om3Var2 = ul3Var.M0;
                    if (i != 202) {
                        if (i == 203) {
                            if (ul3Var.O()) {
                                om3Var2.showDialog(new lv8((e) om3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                ul3Var.h((fc7) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            om3 om3Var3 = new om3(ho4.j(3, "onlySelect", "dialogsType", true));
                            om3Var3.E2 = new gh9((Object) ul3Var, (byte) 25);
                            om3Var2.presentFragment(om3Var3);
                            break;
                        }
                    } else if (om3Var2 != null && om3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(om3Var2.getParentActivity());
                        String G = wi6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) bm.W2(wi6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) wi6.M0(2131745911, null));
                        deVar2.U = spannableStringBuilder;
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), new d0a((byte) 22));
                        alertDialog$Builder2.j(wi6.M0(2131751554, null), new n2a(ul3Var, arrayList2, b2));
                        TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                        if (textView != null) {
                            r1c.X(textView, p0c.k7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    fl3 fl3Var = om3Var.H3;
                    if (fl3Var == null || !fl3Var.c()) {
                        bm3 bm3Var = om3Var.A0;
                        if (bm3Var == null || !bm3Var.n) {
                            aVar = ((e) om3Var).actionBar;
                            if (aVar.C()) {
                                ul3 ul3Var2 = om3Var.D0;
                                if (ul3Var2 != null && ul3Var2.getVisibility() == 0) {
                                    ul3 ul3Var3 = om3Var.D0;
                                    if (ul3Var3.B0) {
                                        ul3Var3.R(false);
                                        break;
                                    }
                                }
                                om3Var.A3(true);
                                break;
                            } else if (om3Var.n2 || om3Var.Y2 != 0 || om3Var.a3 != 0) {
                                om3Var.finishFragment();
                                break;
                            }
                        } else {
                            bm3Var.setIsEditing(false);
                            om3Var.e5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) om3Var).actionBar;
                        if (aVar2.C()) {
                            ul3 ul3Var4 = om3Var.D0;
                            if (ul3Var4 != null && ul3Var4.getVisibility() == 0) {
                                ul3 ul3Var5 = om3Var.D0;
                                if (ul3Var5.B0) {
                                    ul3Var5.R(false);
                                    break;
                                }
                            }
                            om3Var.A3(true);
                            break;
                        } else {
                            om3Var.H3.a();
                            ul3 ul3Var6 = om3Var.D0;
                            if (ul3Var6 != null) {
                                ul3Var6.S();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (om3Var.getParentActivity() != null) {
                        hqa.v = true;
                        hqa.z();
                        int[] iArr = new int[2];
                        om3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) om3Var.getParentActivity()).L0(false, true, (om3Var.g0.getMeasuredWidth() / 2) + iArr[0], (om3Var.g0.getMeasuredHeight() / 2) + iArr[1], new uf3(this, (byte) 7));
                        om3Var.getNotificationsController().Y();
                        om3Var.U2();
                        break;
                    }
                } else if (i == 3) {
                    om3Var.l5(true, true, true, false);
                    om3Var.Z.b(true);
                    break;
                } else if (i == 11) {
                    om3Var.F4(om3Var.F1);
                    break;
                } else if (i == 109) {
                    yk4 yk4Var = new yk4(om3Var, arrayList);
                    yk4Var.p1 = new uv2(this, (byte) 27);
                    om3Var.showDialog(yk4Var);
                    break;
                } else if (i == 110) {
                    vj7 vj7Var = (vj7) om3Var.getMessagesController().T0().get(om3Var.f0[0].h);
                    ArrayList z0 = yk4.z0(om3Var, vj7Var, arrayList, false, false);
                    if (z0.size() + (vj7Var != null ? vj7Var.i.size() : 0) > 100) {
                        om3Var.showDialog(dk.K(om3Var.getParentActivity(), wi6.M0(2131750766, null), wi6.M0(2131750767, null)).a);
                        break;
                    } else {
                        if (!z0.isEmpty()) {
                            ArrayList arrayList3 = vj7Var.i;
                            LongSparseIntArray longSparseIntArray = vj7Var.j;
                            arrayList3.addAll(z0);
                            for (int i3 = 0; i3 < z0.size(); i3++) {
                                Long l = (Long) z0.get(i3);
                                vj7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (vj7Var.c()) {
                                vj7Var.i.clear();
                            }
                            kj4.A0(vj7Var, vj7Var.g, vj7Var.b, vj7Var.c, vj7Var.n, vj7Var.m, vj7Var.h, vj7Var.i, longSparseIntArray, false, false, true, false, false, om3Var, null);
                        }
                        long longValue = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                        UndoView w3 = om3Var.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(z0.size()), vj7Var, null, null);
                        }
                        om3Var.A3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    om3Var.L4(om3Var.K2, i, true, false, null);
                    break;
                }
                break;
            case 14:
                vx3 vx3Var = (vx3) obj;
                int i4 = vx3Var.x;
                ArrayList arrayList4 = vx3Var.e;
                int i5 = vx3Var.y;
                if (i == -1) {
                    if (vx3Var.E == null) {
                        vx3Var.c0();
                        break;
                    } else {
                        vx3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && vx3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(dn7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    en7 messagesStorage = vx3Var.getMessagesStorage();
                    messagesStorage.a.b(new ol7(messagesStorage, i5, arrayList5, b3));
                    SharedPreferences.Editor edit2 = vx3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = nu9.k(i5, "account");
                    i2 = ((e) vx3Var).currentAccount;
                    edit2.putInt(k, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(vx3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(vx3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(vx3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    rx3 rx3Var = vx3Var.E;
                    if (rx3Var != null) {
                        rx3Var.d();
                        break;
                    } else {
                        vx3Var.c0();
                        break;
                    }
                }
                break;
            case 15:
                if (i == -1) {
                    ((g64) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                hi4 hi4Var = (hi4) obj;
                if (i == -1) {
                    if (hi4Var.Z(true)) {
                        hi4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    hi4Var.h0();
                    break;
                }
                break;
            case 17:
                kj4 kj4Var = (kj4) obj;
                if (i == -1) {
                    if (kj4Var.k0(true)) {
                        kj4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    kj4Var.x0();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((FiltersSetupActivity) obj).finishFragment();
                    break;
                }
                break;
            case 19:
                hy4 hy4Var = (hy4) obj;
                if (i == -1) {
                    Runnable runnable = hy4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    hy4Var.f((mv6) hy4Var.j0.get(i - 10), false);
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((e35) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((a45) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((s75) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                gc5 gc5Var = (gc5) obj;
                if (i == -1) {
                    if (gc5Var.onBackPressed(true)) {
                        gc5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    gc5Var.c0();
                    break;
                }
                break;
            case 24:
                pj5 pj5Var = (pj5) obj;
                if (i == -1) {
                    if (pj5Var.h0(true)) {
                        pj5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    pj5Var.t0();
                    break;
                }
                break;
            case 25:
                uj5 uj5Var = (uj5) obj;
                if (i == -1) {
                    uj5Var.finishFragment();
                    break;
                } else if (i == 1 && !uj5Var.L) {
                    if (uj5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) uj5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        bm.D3(uj5Var.c);
                        break;
                    } else {
                        uj5Var.L = true;
                        bm.x1(uj5Var.c);
                        uj5Var.c.setEnabled(false);
                        gxa gxaVar = uj5Var.w;
                        if (gxaVar != null) {
                            gxaVar.b(true);
                        }
                        if (uj5Var.M.g()) {
                            uj5Var.K = true;
                            break;
                        } else {
                            uj5Var.U = uj5Var.getMessagesController().S(uj5Var.c.getText().toString(), uj5Var.J, null, uj5Var.O, uj5Var.R, uj5Var.T, uj5Var.S, uj5Var.V, uj5Var);
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (i == -1) {
                    ((zj5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((kk5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((rl5) obj).finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((xs5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

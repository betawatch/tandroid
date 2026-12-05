// default package

import android.appwidget.AppWidgetManager;
import android.content.SharedPreferences;
import android.os.Bundle;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fp2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        nsa nsaVar;
        yk3 yk3Var;
        a aVar;
        a aVar2;
        int i2;
        a aVar3;
        a aVar4;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((hp2) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((op2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((zp2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                oq2 oq2Var = ((iq2) obj).n;
                if (i == -1) {
                    if (oq2Var.D1) {
                        oq2Var.dismiss();
                        break;
                    } else {
                        oq2Var.q1.d.g3.O(false);
                        oq2Var.j1.D(0);
                        break;
                    }
                } else if (i == 3) {
                    oq2Var.i1.a(true, true);
                    oq2Var.n0(false);
                    oq2Var.I1 = null;
                    oq2Var.w1.g3.O(true);
                    oq2Var.u1.r.getText().clear();
                    oq2Var.u1.r.requestFocus();
                    pl.G3(oq2Var.u1.r);
                    break;
                }
                break;
            case 4:
                oq2 oq2Var2 = ((jq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", oq2Var2.k1);
                    oq2Var2.p1.presentFragment(new op2(bundle));
                    oq2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    oq2Var2.h1.a(true, true);
                    oq2Var2.n0(false);
                    TextUtils.isEmpty(oq2Var2.H1);
                    oq2Var2.H1 = null;
                    oq2Var2.v1.h(0L, oq2Var2.k1, 0L, 0L, null, false, null, true);
                    oq2Var2.t1.r.getText().clear();
                    oq2Var2.t1.r.requestFocus();
                    pl.G3(oq2Var2.t1.r);
                    break;
                }
                break;
            case 5:
                oq2 oq2Var3 = ((iq2) obj).n;
                if (i == -1) {
                    oq2Var3.q1.d.g3.O(false);
                    oq2Var3.j1.D(0);
                    break;
                }
                break;
            case 6:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    nsaVar = ((e) contactsActivity).simpleActionBar;
                    if (nsaVar.M()) {
                        contactsActivity.h0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    lm6 lm6Var = contactsActivity.a0;
                    int m = lm6Var.m();
                    qd qdVar = alertDialog$Builder.a;
                    if (m == 1) {
                        qdVar.S = ag6.M0(2131751507, null);
                        qdVar.U = ag6.M0(2131751508, null);
                    } else {
                        qdVar.S = ag6.G(lm6Var.m(), "DeleteContactsTitle", new Object[0]);
                        qdVar.U = ag6.M0(2131751506, null);
                    }
                    alertDialog$Builder.j(ag6.M0(2131751555, null), new cw2(contactsActivity));
                    alertDialog$Builder.g(ag6.M0(2131752562, null), new dw2((byte) 0));
                    qdVar.show();
                    qdVar.h();
                    break;
                } else if (i == 1) {
                    tla.G0 = !tla.G0;
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putBoolean("sortContactsByName", tla.G0);
                    edit.apply();
                    contactsActivity.r = tla.G0;
                    usa usaVar = contactsActivity.n;
                    if (usaVar != null) {
                        pl.N3(usaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(j63.g).withEndAction(new aw2(contactsActivity, b3));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((h03) obj).finishFragment();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((DataAutoDownloadActivity) obj).finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((DataSettingsActivity) obj).finishFragment();
                    break;
                }
                break;
            case 10:
                if (i == -1) {
                    ((za3) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((zh3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                rl3 rl3Var = (rl3) obj;
                ArrayList arrayList = rl3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (yk3Var = rl3Var.D0) != null) {
                    HashMap hashMap = yk3Var.C0;
                    rl3 rl3Var2 = yk3Var.M0;
                    byte b4 = 22;
                    if (i != 202) {
                        if (i == 203) {
                            if (yk3Var.N()) {
                                rl3Var2.showDialog(new mr8((e) rl3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                yk3Var.i0((e97) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            rl3 rl3Var3 = new rl3(tg4.j(3, "onlySelect", "dialogsType", true));
                            rl3Var3.E2 = new pl9(yk3Var, b4);
                            rl3Var2.presentFragment(rl3Var3);
                            break;
                        }
                    } else if (rl3Var2 != null && rl3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(rl3Var2.getParentActivity());
                        String G = ag6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        qd qdVar2 = alertDialog$Builder2.a;
                        qdVar2.S = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) pl.U2(ag6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) ag6.M0(2131745993, null));
                        qdVar2.U = spannableStringBuilder;
                        alertDialog$Builder2.g(ag6.M0(2131752562, null), new zv9((byte) 22));
                        alertDialog$Builder2.j(ag6.M0(2131751555, null), new q3a(yk3Var, arrayList2, b2));
                        TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                        if (textView != null) {
                            jwb.X(textView, lvb.q7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    jk3 jk3Var = rl3Var.H3;
                    if (jk3Var == null || !jk3Var.c()) {
                        fl3 fl3Var = rl3Var.A0;
                        if (fl3Var == null || !fl3Var.n) {
                            aVar = ((e) rl3Var).actionBar;
                            if (aVar.C()) {
                                yk3 yk3Var2 = rl3Var.D0;
                                if (yk3Var2 != null && yk3Var2.getVisibility() == 0) {
                                    yk3 yk3Var3 = rl3Var.D0;
                                    if (yk3Var3.B0) {
                                        yk3Var3.Q(false);
                                        break;
                                    }
                                }
                                rl3Var.A3(true);
                                break;
                            } else if (rl3Var.n2 || rl3Var.Y2 != 0 || rl3Var.a3 != 0) {
                                rl3Var.finishFragment();
                                break;
                            }
                        } else {
                            fl3Var.setIsEditing(false);
                            rl3Var.d5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) rl3Var).actionBar;
                        if (aVar2.C()) {
                            yk3 yk3Var4 = rl3Var.D0;
                            if (yk3Var4 != null && yk3Var4.getVisibility() == 0) {
                                yk3 yk3Var5 = rl3Var.D0;
                                if (yk3Var5.B0) {
                                    yk3Var5.Q(false);
                                    break;
                                }
                            }
                            rl3Var.A3(true);
                            break;
                        } else {
                            rl3Var.H3.a();
                            yk3 yk3Var6 = rl3Var.D0;
                            if (yk3Var6 != null) {
                                yk3Var6.R();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (rl3Var.getParentActivity() != null) {
                        tla.v = true;
                        tla.x();
                        int[] iArr = new int[2];
                        rl3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) rl3Var.getParentActivity()).K0(false, true, (rl3Var.g0.getMeasuredWidth() / 2) + iArr[0], (rl3Var.g0.getMeasuredHeight() / 2) + iArr[1], new bf3(this, (byte) 7));
                        rl3Var.getNotificationsController().Y();
                        rl3Var.U2();
                        break;
                    }
                } else if (i == 3) {
                    rl3Var.k5(true, true, true, false);
                    rl3Var.Z.b(true);
                    break;
                } else if (i == 11) {
                    rl3Var.E4(rl3Var.F1);
                    break;
                } else if (i == 109) {
                    gk4 gk4Var = new gk4(rl3Var, arrayList);
                    gk4Var.p1 = new dv2(this, (byte) 26);
                    rl3Var.showDialog(gk4Var);
                    break;
                } else if (i == 110) {
                    qg7 qg7Var = (qg7) rl3Var.getMessagesController().T0().get(rl3Var.f0[0].h);
                    ArrayList y0 = gk4.y0(rl3Var, qg7Var, arrayList, false, false);
                    if (y0.size() + (qg7Var != null ? qg7Var.i.size() : 0) > 100) {
                        rl3Var.showDialog(rj.K(rl3Var.getParentActivity(), ag6.M0(2131750767, null), ag6.M0(2131750768, null)).a);
                        break;
                    } else {
                        if (!y0.isEmpty()) {
                            ArrayList arrayList3 = qg7Var.i;
                            LongSparseIntArray longSparseIntArray = qg7Var.j;
                            arrayList3.addAll(y0);
                            for (int i3 = 0; i3 < y0.size(); i3++) {
                                Long l = (Long) y0.get(i3);
                                qg7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (qg7Var.c()) {
                                qg7Var.i.clear();
                            }
                            ri4.z0(qg7Var, qg7Var.g, qg7Var.b, qg7Var.c, qg7Var.n, qg7Var.m, qg7Var.h, qg7Var.i, longSparseIntArray, false, false, true, false, false, rl3Var, null);
                        }
                        long longValue = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        UndoView w3 = rl3Var.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(y0.size()), qg7Var, null, null);
                        }
                        rl3Var.A3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    rl3Var.K4(rl3Var.K2, i, true, false, null);
                    break;
                }
                break;
            case 13:
                xw3 xw3Var = (xw3) obj;
                int i4 = xw3Var.x;
                ArrayList arrayList4 = xw3Var.e;
                int i5 = xw3Var.y;
                if (i == -1) {
                    if (xw3Var.E == null) {
                        xw3Var.c0();
                        break;
                    } else {
                        xw3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && xw3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(zj7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    ak7 messagesStorage = xw3Var.getMessagesStorage();
                    messagesStorage.a.b(new vi7(messagesStorage, i5, arrayList5, b3));
                    SharedPreferences.Editor edit2 = xw3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j = io9.j(i5, "account");
                    i2 = ((e) xw3Var).currentAccount;
                    edit2.putInt(j, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(xw3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(xw3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(xw3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    tw3 tw3Var = xw3Var.E;
                    if (tw3Var != null) {
                        tw3Var.e();
                        break;
                    } else {
                        xw3Var.c0();
                        break;
                    }
                }
                break;
            case 14:
                if (i == -1) {
                    ((l54) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                nh4 nh4Var = (nh4) obj;
                if (i == -1) {
                    if (nh4Var.Z(true)) {
                        nh4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    nh4Var.h0();
                    break;
                }
                break;
            case 16:
                ri4 ri4Var = (ri4) obj;
                if (i == -1) {
                    if (ri4Var.k0(true)) {
                        ri4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ri4Var.w0();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((FiltersSetupActivity) obj).finishFragment();
                    break;
                }
                break;
            case 18:
                cx4 cx4Var = (cx4) obj;
                if (i == -1) {
                    Runnable runnable = cx4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    cx4Var.f((ms6) cx4Var.j0.get(i - 10), false);
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((t05) obj).dismiss();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((q15) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((f55) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                s95 s95Var = (s95) obj;
                if (i == -1) {
                    if (s95Var.onBackPressed(true)) {
                        s95Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    s95Var.c0();
                    break;
                }
                break;
            case 23:
                ug5 ug5Var = (ug5) obj;
                if (i == -1) {
                    if (ug5Var.h0(true)) {
                        ug5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ug5Var.s0();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((ah5) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((fh5) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((qh5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((xi5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                rk5 rk5Var = (rk5) obj;
                if (i == -1) {
                    aVar3 = ((e) rk5Var).actionBar;
                    if (aVar3.C()) {
                        aVar4 = ((e) rk5Var).actionBar;
                        aVar4.B();
                        rk5Var.w.clear();
                        pl.e0(rk5Var.a, new zm0((byte) 16));
                        break;
                    } else {
                        rk5Var.finishFragment();
                        break;
                    }
                }
                break;
            default:
                if (i == -1) {
                    ((cq5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

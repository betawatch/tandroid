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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class tg2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tg2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        vna vnaVar;
        kj3 kj3Var;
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
                vg2 vg2Var = (vg2) obj;
                if (i == -1) {
                    if (vg2Var.onBackPressed(true)) {
                        vg2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    vg2Var.d0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((zn2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((go2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ro2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                gp2 gp2Var = ((zo2) obj).n;
                if (i == -1) {
                    if (gp2Var.H1) {
                        gp2Var.dismiss();
                        break;
                    } else {
                        gp2Var.u1.d.g3.O(false);
                        gp2Var.n1.F(0);
                        break;
                    }
                } else if (i == 3) {
                    gp2Var.m1.a(true, true);
                    gp2Var.r0(false);
                    gp2Var.M1 = null;
                    gp2Var.A1.g3.O(true);
                    gp2Var.y1.r.getText().clear();
                    gp2Var.y1.r.requestFocus();
                    gl.F3(gp2Var.y1.r);
                    break;
                }
                break;
            case 5:
                gp2 gp2Var2 = ((ap2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", gp2Var2.o1);
                    gp2Var2.t1.presentFragment(new go2(bundle));
                    gp2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    gp2Var2.l1.a(true, true);
                    gp2Var2.r0(false);
                    TextUtils.isEmpty(gp2Var2.L1);
                    gp2Var2.L1 = null;
                    gp2Var2.z1.h(0L, gp2Var2.o1, 0L, 0L, null, false, null, true);
                    gp2Var2.x1.r.getText().clear();
                    gp2Var2.x1.r.requestFocus();
                    gl.F3(gp2Var2.x1.r);
                    break;
                }
                break;
            case 6:
                gp2 gp2Var3 = ((zo2) obj).n;
                if (i == -1) {
                    gp2Var3.u1.d.g3.O(false);
                    gp2Var3.n1.F(0);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    vnaVar = ((e) contactsActivity).simpleActionBar;
                    if (vnaVar.z()) {
                        contactsActivity.g0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    ej6 ej6Var = contactsActivity.a0;
                    int m = ej6Var.m();
                    hd hdVar = alertDialog$Builder.a;
                    if (m == 1) {
                        hdVar.S = sc6.M0(2131751507, null);
                        hdVar.U = sc6.M0(2131751508, null);
                    } else {
                        hdVar.S = sc6.G(ej6Var.m(), "DeleteContactsTitle", new Object[0]);
                        hdVar.U = sc6.M0(2131751506, null);
                    }
                    alertDialog$Builder.j(sc6.M0(2131751555, null), new pu2(contactsActivity));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), new h22((byte) 28));
                    hdVar.show();
                    hdVar.h();
                    break;
                } else if (i == 1) {
                    kha.H0 = !kha.H0;
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    edit.putBoolean("sortContactsByName", kha.H0);
                    edit.apply();
                    contactsActivity.r = kha.H0;
                    doa doaVar = contactsActivity.n;
                    if (doaVar != null) {
                        gl.M3(doaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(t43.g).withEndAction(new nu2(contactsActivity, b3));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((ty2) obj).finishFragment();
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
                    ((j93) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((kg3) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                dk3 dk3Var = (dk3) obj;
                ArrayList arrayList = dk3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (kj3Var = dk3Var.D0) != null) {
                    HashMap hashMap = kj3Var.C0;
                    dk3 dk3Var2 = kj3Var.M0;
                    if (i != 202) {
                        if (i == 203) {
                            if (kj3Var.P()) {
                                dk3Var2.showDialog(new an8((e) dk3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                kj3Var.r((y57) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            dk3 dk3Var3 = new dk3(me4.j(3, "onlySelect", "dialogsType", true));
                            dk3Var3.E2 = new ud9(kj3Var, (byte) 23);
                            dk3Var2.presentFragment(dk3Var3);
                            break;
                        }
                    } else if (dk3Var2 != null && dk3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dk3Var2.getParentActivity());
                        String G = sc6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.S = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) gl.T2(sc6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) sc6.M0(2131746038, null));
                        hdVar2.U = spannableStringBuilder;
                        alertDialog$Builder2.g(sc6.M0(2131752562, null), new eu9((byte) 7));
                        alertDialog$Builder2.j(sc6.M0(2131751555, null), new kz9(kj3Var, arrayList2, b2));
                        TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                        if (textView != null) {
                            nrb.X(textView, pqb.q7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    ui3 ui3Var = dk3Var.H3;
                    if (ui3Var == null || !ui3Var.c()) {
                        rj3 rj3Var = dk3Var.A0;
                        if (rj3Var == null || !rj3Var.n) {
                            aVar = ((e) dk3Var).actionBar;
                            if (aVar.z()) {
                                kj3 kj3Var2 = dk3Var.D0;
                                if (kj3Var2 != null && kj3Var2.getVisibility() == 0) {
                                    kj3 kj3Var3 = dk3Var.D0;
                                    if (kj3Var3.B0) {
                                        kj3Var3.S(false);
                                        break;
                                    }
                                }
                                dk3Var.z3(true);
                                break;
                            } else if (dk3Var.n2 || dk3Var.Y2 != 0 || dk3Var.a3 != 0) {
                                dk3Var.finishFragment();
                                break;
                            }
                        } else {
                            rj3Var.setIsEditing(false);
                            dk3Var.c5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) dk3Var).actionBar;
                        if (aVar2.z()) {
                            kj3 kj3Var4 = dk3Var.D0;
                            if (kj3Var4 != null && kj3Var4.getVisibility() == 0) {
                                kj3 kj3Var5 = dk3Var.D0;
                                if (kj3Var5.B0) {
                                    kj3Var5.S(false);
                                    break;
                                }
                            }
                            dk3Var.z3(true);
                            break;
                        } else {
                            dk3Var.H3.a();
                            kj3 kj3Var6 = dk3Var.D0;
                            if (kj3Var6 != null) {
                                kj3Var6.T();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (dk3Var.getParentActivity() != null) {
                        kha.w = true;
                        kha.x();
                        int[] iArr = new int[2];
                        dk3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) dk3Var.getParentActivity()).K0(false, true, (dk3Var.g0.getMeasuredWidth() / 2) + iArr[0], (dk3Var.g0.getMeasuredHeight() / 2) + iArr[1], new ih3(this, (byte) 5));
                        dk3Var.getNotificationsController().Y();
                        dk3Var.T2();
                        break;
                    }
                } else if (i == 3) {
                    dk3Var.j5(true, true, true, false);
                    dk3Var.Z.b(true);
                    break;
                } else if (i == 11) {
                    dk3Var.D4(dk3Var.F1);
                    break;
                } else if (i == 109) {
                    xh4 xh4Var = new xh4(dk3Var, arrayList);
                    xh4Var.t1 = new qt2(this, (byte) 26);
                    dk3Var.showDialog(xh4Var);
                    break;
                } else if (i == 110) {
                    id7 id7Var = (id7) dk3Var.getMessagesController().T0().get(dk3Var.f0[0].h);
                    ArrayList E0 = xh4.E0(dk3Var, id7Var, arrayList, false, false);
                    if (E0.size() + (id7Var != null ? id7Var.i.size() : 0) > 100) {
                        dk3Var.showDialog(ij.K(dk3Var.getParentActivity(), sc6.M0(2131750767, null), sc6.M0(2131750768, null)).a);
                        break;
                    } else {
                        if (!E0.isEmpty()) {
                            ArrayList arrayList3 = id7Var.i;
                            LongSparseIntArray longSparseIntArray = id7Var.j;
                            arrayList3.addAll(E0);
                            for (int i3 = 0; i3 < E0.size(); i3++) {
                                Long l = (Long) E0.get(i3);
                                id7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (id7Var.c()) {
                                id7Var.i.clear();
                            }
                            kg4.y0(id7Var, id7Var.g, id7Var.b, id7Var.c, id7Var.n, id7Var.m, id7Var.h, id7Var.i, longSparseIntArray, false, false, true, false, false, dk3Var, null);
                        }
                        long longValue = E0.size() == 1 ? ((Long) E0.get(0)).longValue() : 0L;
                        UndoView v3 = dk3Var.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(E0.size()), id7Var, null, null);
                        }
                        dk3Var.z3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    dk3Var.J4(dk3Var.K2, i, true, false, null);
                    break;
                }
                break;
            case 14:
                av3 av3Var = (av3) obj;
                int i4 = av3Var.x;
                ArrayList arrayList4 = av3Var.e;
                int i5 = av3Var.y;
                if (i == -1) {
                    if (av3Var.E == null) {
                        av3Var.a0();
                        break;
                    } else {
                        av3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && av3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(qg7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    rg7 messagesStorage = av3Var.getMessagesStorage();
                    messagesStorage.a.c(new kf7(messagesStorage, i5, arrayList5, b3));
                    SharedPreferences.Editor edit2 = av3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = ck9.k(i5, "account");
                    i2 = ((e) av3Var).currentAccount;
                    edit2.putInt(k, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(av3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(av3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(av3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    wu3 wu3Var = av3Var.E;
                    if (wu3Var != null) {
                        wu3Var.m();
                        break;
                    } else {
                        av3Var.a0();
                        break;
                    }
                }
                break;
            case 15:
                if (i == -1) {
                    ((q34) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                gf4 gf4Var = (gf4) obj;
                if (i == -1) {
                    if (gf4Var.X(true)) {
                        gf4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    gf4Var.f0();
                    break;
                }
                break;
            case 17:
                kg4 kg4Var = (kg4) obj;
                if (i == -1) {
                    if (kg4Var.i0(true)) {
                        kg4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    kg4Var.u0();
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
                tu4 tu4Var = (tu4) obj;
                if (i == -1) {
                    Runnable runnable = tu4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    tu4Var.e((hp6) tu4Var.h0.get(i - 10), false);
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((yx4) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((vy4) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((j25) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                o65 o65Var = (o65) obj;
                if (i == -1) {
                    if (o65Var.onBackPressed(true)) {
                        o65Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    o65Var.a0();
                    break;
                }
                break;
            case 24:
                pd5 pd5Var = (pd5) obj;
                if (i == -1) {
                    if (pd5Var.f0(true)) {
                        pd5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    pd5Var.q0();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((vd5) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((be5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((le5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((sf5) obj).finishFragment();
                    break;
                }
                break;
            default:
                mh5 mh5Var = (mh5) obj;
                if (i == -1) {
                    aVar3 = ((e) mh5Var).actionBar;
                    if (aVar3.z()) {
                        aVar4 = ((e) mh5Var).actionBar;
                        aVar4.y();
                        mh5Var.w.clear();
                        gl.e0(mh5Var.a, new bm0((byte) 16));
                        break;
                    } else {
                        mh5Var.finishFragment();
                        break;
                    }
                }
                break;
        }
    }
}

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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jp2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        ata ataVar;
        el3 el3Var;
        a aVar;
        a aVar2;
        int i2;
        a aVar3;
        a aVar4;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((lp2) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((sp2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((dq2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                sq2 sq2Var = ((mq2) obj).n;
                if (i == -1) {
                    if (sq2Var.D1) {
                        sq2Var.dismiss();
                        break;
                    } else {
                        sq2Var.q1.d.h3.O(false);
                        sq2Var.j1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    sq2Var.i1.a(true, true);
                    sq2Var.n0(false);
                    sq2Var.I1 = null;
                    sq2Var.w1.h3.O(true);
                    sq2Var.u1.r.getText().clear();
                    sq2Var.u1.r.requestFocus();
                    ul.G3(sq2Var.u1.r);
                    break;
                }
                break;
            case 4:
                sq2 sq2Var2 = ((nq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", sq2Var2.k1);
                    sq2Var2.p1.presentFragment(new sp2(bundle));
                    sq2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    sq2Var2.h1.a(true, true);
                    sq2Var2.n0(false);
                    TextUtils.isEmpty(sq2Var2.H1);
                    sq2Var2.H1 = null;
                    sq2Var2.v1.h(0L, sq2Var2.k1, 0L, 0L, null, false, null, true);
                    sq2Var2.t1.r.getText().clear();
                    sq2Var2.t1.r.requestFocus();
                    ul.G3(sq2Var2.t1.r);
                    break;
                }
                break;
            case 5:
                sq2 sq2Var3 = ((mq2) obj).n;
                if (i == -1) {
                    sq2Var3.q1.d.h3.O(false);
                    sq2Var3.j1.E(0);
                    break;
                }
                break;
            case 6:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    ataVar = ((e) contactsActivity).simpleActionBar;
                    if (ataVar.M()) {
                        contactsActivity.h0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    qm6 qm6Var = contactsActivity.a0;
                    int m = qm6Var.m();
                    wd wdVar = alertDialog$Builder.a;
                    if (m == 1) {
                        wdVar.S = fg6.M0(2131751508, null);
                        wdVar.U = fg6.M0(2131751509, null);
                    } else {
                        wdVar.S = fg6.G(qm6Var.m(), "DeleteContactsTitle", new Object[0]);
                        wdVar.U = fg6.M0(2131751507, null);
                    }
                    alertDialog$Builder.j(fg6.M0(2131751556, null), new hw2(contactsActivity));
                    alertDialog$Builder.g(fg6.M0(2131752563, null), new iw2((byte) 0));
                    wdVar.show();
                    wdVar.k();
                    break;
                } else if (i == 1) {
                    fma.G0 = !fma.G0;
                    SharedPreferences.Editor edit = qh7.e1().edit();
                    edit.putBoolean("sortContactsByName", fma.G0);
                    edit.apply();
                    contactsActivity.r = fma.G0;
                    hta htaVar = contactsActivity.n;
                    if (htaVar != null) {
                        ul.N3(htaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(n63.g).withEndAction(new fw2(contactsActivity, b2));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((m03) obj).finishFragment();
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
                    ((eb3) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((fi3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                xl3 xl3Var = (xl3) obj;
                ArrayList arrayList = xl3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (el3Var = xl3Var.D0) != null) {
                    HashMap hashMap = el3Var.C0;
                    xl3 xl3Var2 = el3Var.M0;
                    if (i != 202) {
                        if (i == 203) {
                            if (el3Var.O()) {
                                xl3Var2.showDialog(new tr8((e) xl3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                el3Var.p((k97) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            xl3 xl3Var3 = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
                            xl3Var3.E2 = new am9(el3Var, (byte) 22);
                            xl3Var2.presentFragment(xl3Var3);
                            break;
                        }
                    } else if (xl3Var2 != null && xl3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xl3Var2.getParentActivity());
                        String G = fg6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        wd wdVar2 = alertDialog$Builder2.a;
                        wdVar2.S = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) ul.U2(fg6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) fg6.M0(2131745994, null));
                        wdVar2.U = spannableStringBuilder;
                        alertDialog$Builder2.g(fg6.M0(2131752563, null), new kw9((byte) 21));
                        alertDialog$Builder2.j(fg6.M0(2131751556, null), new bf8((Object) el3Var, (Object) arrayList2, (byte) 29));
                        TextView textView = (TextView) alertDialog$Builder2.o().f(-1);
                        if (textView != null) {
                            qwb.X(textView, svb.q7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    pk3 pk3Var = xl3Var.H3;
                    if (pk3Var == null || !pk3Var.c()) {
                        ll3 ll3Var = xl3Var.A0;
                        if (ll3Var == null || !ll3Var.n) {
                            aVar = ((e) xl3Var).actionBar;
                            if (aVar.C()) {
                                el3 el3Var2 = xl3Var.D0;
                                if (el3Var2 != null && el3Var2.getVisibility() == 0) {
                                    el3 el3Var3 = xl3Var.D0;
                                    if (el3Var3.B0) {
                                        el3Var3.R(false);
                                        break;
                                    }
                                }
                                xl3Var.z3(true);
                                break;
                            } else if (xl3Var.n2 || xl3Var.Y2 != 0 || xl3Var.a3 != 0) {
                                xl3Var.finishFragment();
                                break;
                            }
                        } else {
                            ll3Var.setIsEditing(false);
                            xl3Var.d5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) xl3Var).actionBar;
                        if (aVar2.C()) {
                            el3 el3Var4 = xl3Var.D0;
                            if (el3Var4 != null && el3Var4.getVisibility() == 0) {
                                el3 el3Var5 = xl3Var.D0;
                                if (el3Var5.B0) {
                                    el3Var5.R(false);
                                    break;
                                }
                            }
                            xl3Var.z3(true);
                            break;
                        } else {
                            xl3Var.H3.a();
                            el3 el3Var6 = xl3Var.D0;
                            if (el3Var6 != null) {
                                el3Var6.S();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (xl3Var.getParentActivity() != null) {
                        fma.w = true;
                        fma.x();
                        int[] iArr = new int[2];
                        xl3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) xl3Var.getParentActivity()).K0(false, true, (xl3Var.g0.getMeasuredWidth() / 2) + iArr[0], (xl3Var.g0.getMeasuredHeight() / 2) + iArr[1], new hf3(this, (byte) 7));
                        xl3Var.getNotificationsController().Y();
                        xl3Var.T2();
                        break;
                    }
                } else if (i == 3) {
                    xl3Var.k5(true, true, true, false);
                    xl3Var.Z.b(true);
                    break;
                } else if (i == 11) {
                    xl3Var.E4(xl3Var.F1);
                    break;
                } else if (i == 109) {
                    ik4 ik4Var = new ik4(xl3Var, arrayList);
                    ik4Var.p1 = new yv2(this, (byte) 26);
                    xl3Var.showDialog(ik4Var);
                    break;
                } else if (i == 110) {
                    wg7 wg7Var = (wg7) xl3Var.getMessagesController().T0().get(xl3Var.f0[0].h);
                    ArrayList y0 = ik4.y0(xl3Var, wg7Var, arrayList, false, false);
                    if (y0.size() + (wg7Var != null ? wg7Var.i.size() : 0) > 100) {
                        xl3Var.showDialog(xj.K(xl3Var.getParentActivity(), fg6.M0(2131750768, null), fg6.M0(2131750769, null)).a);
                        break;
                    } else {
                        if (!y0.isEmpty()) {
                            ArrayList arrayList3 = wg7Var.i;
                            LongSparseIntArray longSparseIntArray = wg7Var.j;
                            arrayList3.addAll(y0);
                            for (int i3 = 0; i3 < y0.size(); i3++) {
                                Long l = (Long) y0.get(i3);
                                wg7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (wg7Var.c()) {
                                wg7Var.i.clear();
                            }
                            vi4.z0(wg7Var, wg7Var.g, wg7Var.b, wg7Var.c, wg7Var.n, wg7Var.m, wg7Var.h, wg7Var.i, longSparseIntArray, false, false, true, false, false, xl3Var, null);
                        }
                        long longValue = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        UndoView v3 = xl3Var.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(y0.size()), wg7Var, null, null);
                        }
                        xl3Var.z3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    xl3Var.K4(xl3Var.K2, i, true, false, null);
                    break;
                }
                break;
            case 13:
                bx3 bx3Var = (bx3) obj;
                int i4 = bx3Var.x;
                ArrayList arrayList4 = bx3Var.e;
                int i5 = bx3Var.y;
                if (i == -1) {
                    if (bx3Var.E == null) {
                        bx3Var.c0();
                        break;
                    } else {
                        bx3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && bx3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(fk7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    gk7 messagesStorage = bx3Var.getMessagesStorage();
                    messagesStorage.a.b(new bj7(messagesStorage, i5, arrayList5, b2));
                    SharedPreferences.Editor edit2 = bx3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = to9.k(i5, "account");
                    i2 = ((e) bx3Var).currentAccount;
                    edit2.putInt(k, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(bx3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(bx3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(bx3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    xw3 xw3Var = bx3Var.E;
                    if (xw3Var != null) {
                        xw3Var.m();
                        break;
                    } else {
                        bx3Var.c0();
                        break;
                    }
                }
                break;
            case 14:
                if (i == -1) {
                    ((p54) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                rh4 rh4Var = (rh4) obj;
                if (i == -1) {
                    if (rh4Var.Z(true)) {
                        rh4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    rh4Var.h0();
                    break;
                }
                break;
            case 16:
                vi4 vi4Var = (vi4) obj;
                if (i == -1) {
                    if (vi4Var.k0(true)) {
                        vi4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    vi4Var.w0();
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
                hx4 hx4Var = (hx4) obj;
                if (i == -1) {
                    Runnable runnable = hx4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    hx4Var.f((ss6) hx4Var.j0.get(i - 10), false);
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((z05) obj).dismiss();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((w15) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((l55) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                y95 y95Var = (y95) obj;
                if (i == -1) {
                    if (y95Var.onBackPressed(true)) {
                        y95Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    y95Var.c0();
                    break;
                }
                break;
            case 23:
                ah5 ah5Var = (ah5) obj;
                if (i == -1) {
                    if (ah5Var.h0(true)) {
                        ah5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ah5Var.s0();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((gh5) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((lh5) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((wh5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((dj5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                xk5 xk5Var = (xk5) obj;
                if (i == -1) {
                    aVar3 = ((e) xk5Var).actionBar;
                    if (aVar3.C()) {
                        aVar4 = ((e) xk5Var).actionBar;
                        aVar4.B();
                        xk5Var.w.clear();
                        ul.e0(xk5Var.a, new en0((byte) 16));
                        break;
                    } else {
                        xk5Var.finishFragment();
                        break;
                    }
                }
                break;
            default:
                if (i == -1) {
                    ((jq5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

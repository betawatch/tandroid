// default package

import android.appwidget.AppWidgetManager;
import android.content.Intent;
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
import org.telegram.ui.ChatsWidgetConfigActivity;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qh2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        eoa eoaVar;
        hk3 hk3Var;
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
                sh2 sh2Var = (sh2) obj;
                if (i == -1) {
                    if (sh2Var.onBackPressed(true)) {
                        sh2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    sh2Var.f0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((wo2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((dp2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((op2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                dq2 dq2Var = ((xp2) obj).n;
                if (i == -1) {
                    if (dq2Var.H1) {
                        dq2Var.dismiss();
                        break;
                    } else {
                        dq2Var.u1.d.g3.O(false);
                        dq2Var.n1.F(0);
                        break;
                    }
                } else if (i == 3) {
                    dq2Var.m1.a(true, true);
                    dq2Var.s0(false);
                    dq2Var.M1 = null;
                    dq2Var.A1.g3.O(true);
                    dq2Var.y1.r.getText().clear();
                    dq2Var.y1.r.requestFocus();
                    hm.E3(dq2Var.y1.r);
                    break;
                }
                break;
            case 5:
                dq2 dq2Var2 = ((yp2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", dq2Var2.o1);
                    dq2Var2.t1.presentFragment(new dp2(bundle));
                    dq2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    dq2Var2.l1.a(true, true);
                    dq2Var2.s0(false);
                    TextUtils.isEmpty(dq2Var2.L1);
                    dq2Var2.L1 = null;
                    dq2Var2.z1.h(0L, dq2Var2.o1, 0L, 0L, null, false, null, true);
                    dq2Var2.x1.r.getText().clear();
                    dq2Var2.x1.r.requestFocus();
                    hm.E3(dq2Var2.x1.r);
                    break;
                }
                break;
            case 6:
                dq2 dq2Var3 = ((xp2) obj).n;
                if (i == -1) {
                    dq2Var3.u1.d.g3.O(false);
                    dq2Var3.n1.F(0);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    eoaVar = ((e) contactsActivity).simpleActionBar;
                    if (eoaVar.z()) {
                        contactsActivity.i0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    zj6 zj6Var = contactsActivity.a0;
                    int m = zj6Var.m();
                    ie ieVar = alertDialog$Builder.a;
                    if (m == 1) {
                        ieVar.S = nd6.M0(2131751483, null);
                        ieVar.U = nd6.M0(2131751484, null);
                    } else {
                        ieVar.S = nd6.G(zj6Var.m(), "DeleteContactsTitle", new Object[0]);
                        ieVar.U = nd6.M0(2131751482, null);
                    }
                    alertDialog$Builder.j(nd6.M0(2131751531, null), new lv2(contactsActivity));
                    alertDialog$Builder.g(nd6.M0(2131752538, null), new mv2((byte) 0));
                    ieVar.show();
                    ieVar.h();
                    break;
                } else if (i == 1) {
                    rha.H0 = !rha.H0;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    edit.putBoolean("sortContactsByName", rha.H0);
                    edit.apply();
                    contactsActivity.r = rha.H0;
                    moa moaVar = contactsActivity.n;
                    if (moaVar != null) {
                        hm.L3(moaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(r53.g).withEndAction(new jv2(contactsActivity, b3));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((qz2) obj).finishFragment();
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
                    ((ia3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((kh3) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                bl3 bl3Var = (bl3) obj;
                ArrayList arrayList = bl3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (hk3Var = bl3Var.D0) != null) {
                    HashMap hashMap = hk3Var.C0;
                    bl3 bl3Var2 = hk3Var.M0;
                    if (i != 202) {
                        if (i == 203) {
                            if (hk3Var.P()) {
                                bl3Var2.showDialog(new jn8((e) bl3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                hk3Var.r((s67) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            bl3 bl3Var3 = new bl3(te4.j(3, "onlySelect", "dialogsType", true));
                            bl3Var3.E2 = new y89((Object) hk3Var, (byte) 25);
                            bl3Var2.presentFragment(bl3Var3);
                            break;
                        }
                    } else if (bl3Var2 != null && bl3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bl3Var2.getParentActivity());
                        String G = nd6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        ie ieVar2 = alertDialog$Builder2.a;
                        ieVar2.S = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) nd6.M0(2131746014, null));
                        ieVar2.U = spannableStringBuilder;
                        alertDialog$Builder2.g(nd6.M0(2131752538, null), new ou9((byte) 13));
                        alertDialog$Builder2.j(nd6.M0(2131751531, null), new sz9(hk3Var, arrayList2, b2));
                        TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                        if (textView != null) {
                            asb.X(textView, brb.q7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    sj3 sj3Var = bl3Var.H3;
                    if (sj3Var == null || !sj3Var.c()) {
                        ok3 ok3Var = bl3Var.A0;
                        if (ok3Var == null || !ok3Var.n) {
                            aVar = ((e) bl3Var).actionBar;
                            if (aVar.z()) {
                                hk3 hk3Var2 = bl3Var.D0;
                                if (hk3Var2 != null && hk3Var2.getVisibility() == 0) {
                                    hk3 hk3Var3 = bl3Var.D0;
                                    if (hk3Var3.B0) {
                                        hk3Var3.S(false);
                                        break;
                                    }
                                }
                                bl3Var.A3(true);
                                break;
                            } else if (bl3Var.n2 || bl3Var.Y2 != 0 || bl3Var.a3 != 0) {
                                bl3Var.finishFragment();
                                break;
                            }
                        } else {
                            ok3Var.setIsEditing(false);
                            bl3Var.d5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) bl3Var).actionBar;
                        if (aVar2.z()) {
                            hk3 hk3Var4 = bl3Var.D0;
                            if (hk3Var4 != null && hk3Var4.getVisibility() == 0) {
                                hk3 hk3Var5 = bl3Var.D0;
                                if (hk3Var5.B0) {
                                    hk3Var5.S(false);
                                    break;
                                }
                            }
                            bl3Var.A3(true);
                            break;
                        } else {
                            bl3Var.H3.a();
                            hk3 hk3Var6 = bl3Var.D0;
                            if (hk3Var6 != null) {
                                hk3Var6.T();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (bl3Var.getParentActivity() != null) {
                        rha.w = true;
                        rha.x();
                        int[] iArr = new int[2];
                        bl3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) bl3Var.getParentActivity()).K0(false, true, (bl3Var.g0.getMeasuredWidth() / 2) + iArr[0], (bl3Var.g0.getMeasuredHeight() / 2) + iArr[1], new ke3(this, (byte) 7));
                        bl3Var.getNotificationsController().Y();
                        bl3Var.U2();
                        break;
                    }
                } else if (i == 3) {
                    bl3Var.k5(true, true, true, false);
                    bl3Var.Z.b(true);
                    break;
                } else if (i == 11) {
                    bl3Var.E4(bl3Var.F1);
                    break;
                } else if (i == 109) {
                    gi4 gi4Var = new gi4(bl3Var, arrayList);
                    gi4Var.t1 = new uh2(this, (byte) 28);
                    bl3Var.showDialog(gi4Var);
                    break;
                } else if (i == 110) {
                    ee7 ee7Var = (ee7) bl3Var.getMessagesController().U0().get(bl3Var.f0[0].h);
                    ArrayList E0 = gi4.E0(bl3Var, ee7Var, arrayList, false, false);
                    if (E0.size() + (ee7Var != null ? ee7Var.i.size() : 0) > 100) {
                        bl3Var.showDialog(jk.K(bl3Var.getParentActivity(), nd6.M0(2131750743, null), nd6.M0(2131750744, null)).a);
                        break;
                    } else {
                        if (!E0.isEmpty()) {
                            ArrayList arrayList3 = ee7Var.i;
                            LongSparseIntArray longSparseIntArray = ee7Var.j;
                            arrayList3.addAll(E0);
                            for (int i3 = 0; i3 < E0.size(); i3++) {
                                Long l = (Long) E0.get(i3);
                                ee7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (ee7Var.c()) {
                                ee7Var.i.clear();
                            }
                            rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, longSparseIntArray, false, false, true, false, false, bl3Var, null);
                        }
                        long longValue = E0.size() == 1 ? ((Long) E0.get(0)).longValue() : 0L;
                        UndoView w3 = bl3Var.w3();
                        if (w3 != null) {
                            w3.k(longValue, 21, Integer.valueOf(E0.size()), ee7Var, null, null);
                        }
                        bl3Var.A3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    bl3Var.K4(bl3Var.K2, i, true, false, null);
                    break;
                }
                break;
            case 14:
                xv3 xv3Var = (xv3) obj;
                int i4 = xv3Var.x;
                ArrayList arrayList4 = xv3Var.e;
                int i5 = xv3Var.y;
                if (i == -1) {
                    if (xv3Var.E == null) {
                        xv3Var.c0();
                        break;
                    } else {
                        xv3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && xv3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(mh7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    nh7 messagesStorage = xv3Var.getMessagesStorage();
                    messagesStorage.a.c(new gg7(messagesStorage, i5, arrayList5, b3));
                    SharedPreferences.Editor edit2 = xv3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = mk9.k(i5, "account");
                    i2 = ((e) xv3Var).currentAccount;
                    edit2.putInt(k, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(xv3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(xv3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(xv3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    uh2 uh2Var = xv3Var.E;
                    if (uh2Var != null) {
                        byte b4 = uh2Var.a;
                        Object obj2 = uh2Var.b;
                        switch (b4) {
                            case 0:
                                ChatsWidgetConfigActivity chatsWidgetConfigActivity = (ChatsWidgetConfigActivity) obj2;
                                int i7 = ChatsWidgetConfigActivity.G;
                                Intent intent = new Intent();
                                intent.putExtra("appWidgetId", chatsWidgetConfigActivity.F);
                                chatsWidgetConfigActivity.setResult(-1, intent);
                                chatsWidgetConfigActivity.finish();
                                break;
                            default:
                                ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) obj2;
                                int i8 = ContactsWidgetConfigActivity.G;
                                Intent intent2 = new Intent();
                                intent2.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
                                contactsWidgetConfigActivity.setResult(-1, intent2);
                                contactsWidgetConfigActivity.finish();
                                break;
                        }
                    } else {
                        xv3Var.c0();
                        break;
                    }
                }
                break;
            case 15:
                if (i == -1) {
                    ((m44) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                nf4 nf4Var = (nf4) obj;
                if (i == -1) {
                    if (nf4Var.Z(true)) {
                        nf4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    nf4Var.h0();
                    break;
                }
                break;
            case 17:
                rg4 rg4Var = (rg4) obj;
                if (i == -1) {
                    if (rg4Var.k0(true)) {
                        rg4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    rg4Var.w0();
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
                cv4 cv4Var = (cv4) obj;
                if (i == -1) {
                    Runnable runnable = cv4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    cv4Var.f((bq6) cv4Var.j0.get(i - 10), false);
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((uy4) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((rz4) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((e35) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                j75 j75Var = (j75) obj;
                if (i == -1) {
                    if (j75Var.onBackPressed(true)) {
                        j75Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    j75Var.c0();
                    break;
                }
                break;
            case 24:
                le5 le5Var = (le5) obj;
                if (i == -1) {
                    if (le5Var.h0(true)) {
                        le5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    le5Var.s0();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((re5) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((we5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((gf5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((ng5) obj).finishFragment();
                    break;
                }
                break;
            default:
                ii5 ii5Var = (ii5) obj;
                if (i == -1) {
                    aVar3 = ((e) ii5Var).actionBar;
                    if (aVar3.z()) {
                        aVar4 = ((e) ii5Var).actionBar;
                        aVar4.y();
                        ii5Var.w.clear();
                        hm.d0(ii5Var.a, new bn0((byte) 16));
                        break;
                    } else {
                        ii5Var.finishFragment();
                        break;
                    }
                }
                break;
        }
    }
}

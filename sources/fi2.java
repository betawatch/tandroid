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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fi2 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c6
    public final void b(int i) {
        mta mtaVar;
        hm3 hm3Var;
        a aVar;
        a aVar2;
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                hi2 hi2Var = (hi2) obj;
                if (i == -1) {
                    if (hi2Var.onBackPressed(true)) {
                        hi2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    hi2Var.n0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((mp2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((tp2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((fq2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                tq2 tq2Var = ((nq2) obj).n;
                if (i == -1) {
                    if (tq2Var.G1) {
                        tq2Var.dismiss();
                        break;
                    } else {
                        tq2Var.t1.d.j3.O(false);
                        tq2Var.m1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    tq2Var.l1.a(true, true);
                    tq2Var.o0(false);
                    tq2Var.L1 = null;
                    tq2Var.z1.j3.O(true);
                    tq2Var.x1.r.getText().clear();
                    tq2Var.x1.r.requestFocus();
                    nm.J3(tq2Var.x1.r);
                    break;
                }
                break;
            case 5:
                tq2 tq2Var2 = ((oq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", tq2Var2.n1);
                    tq2Var2.s1.presentFragment(new tp2(bundle));
                    tq2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    tq2Var2.k1.a(true, true);
                    tq2Var2.o0(false);
                    TextUtils.isEmpty(tq2Var2.K1);
                    tq2Var2.K1 = null;
                    tq2Var2.y1.h(0L, tq2Var2.n1, 0L, 0L, null, false, null, true);
                    tq2Var2.w1.r.getText().clear();
                    tq2Var2.w1.r.requestFocus();
                    nm.J3(tq2Var2.w1.r);
                    break;
                }
                break;
            case 6:
                tq2 tq2Var3 = ((nq2) obj).n;
                if (i == -1) {
                    tq2Var3.t1.d.j3.O(false);
                    tq2Var3.m1.E(0);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    mtaVar = ((e) contactsActivity).simpleActionBar;
                    if (mtaVar.N()) {
                        contactsActivity.p0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    xo6 xo6Var = contactsActivity.d0;
                    int m = xo6Var.m();
                    ze zeVar = alertDialog$Builder.a;
                    if (m == 1) {
                        zeVar.V = ki6.M0(2131751473, null);
                        zeVar.X = ki6.M0(2131751474, null);
                    } else {
                        zeVar.V = ki6.G(xo6Var.m(), "DeleteContactsTitle", new Object[0]);
                        zeVar.X = ki6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(ki6.M0(2131751521, null), new fw2(contactsActivity));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), new jp2((byte) 3));
                    zeVar.show();
                    zeVar.i();
                    break;
                } else if (i == 1) {
                    fna.H0 = !fna.H0;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putBoolean("sortContactsByName", fna.H0);
                    edit.apply();
                    contactsActivity.r = fna.H0;
                    tta ttaVar = contactsActivity.n;
                    if (ttaVar != null) {
                        nm.Q3(ttaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(h63.g).withEndAction(new dw2(contactsActivity, b2));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((f03) obj).finishFragment();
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
                    ((ab3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((kj3) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                zm3 zm3Var = (zm3) obj;
                ArrayList arrayList = zm3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (hm3Var = zm3Var.G0) != null) {
                    HashMap hashMap = hm3Var.F0;
                    zm3 zm3Var2 = hm3Var.P0;
                    if (i != 202) {
                        if (i == 203) {
                            if (hm3Var.O()) {
                                zm3Var2.showDialog(new lt8((e) zm3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                hm3Var.m((xa7) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            zm3 zm3Var3 = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
                            zm3Var3.H2 = new tb9((Object) hm3Var, (byte) 26);
                            zm3Var2.presentFragment(zm3Var3);
                            break;
                        }
                    } else if (zm3Var2 != null && zm3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(zm3Var2.getParentActivity());
                        String G = ki6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        ze zeVar2 = alertDialog$Builder2.a;
                        zeVar2.V = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) nm.X2(ki6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) ki6.M0(2131745883, null));
                        zeVar2.X = spannableStringBuilder;
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), new dm9((byte) 27));
                        alertDialog$Builder2.j(ki6.M0(2131751521, null), new dx9((Object) hm3Var, (Object) arrayList2, (byte) 4));
                        TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                        if (textView != null) {
                            cke.X(textView, aje.k7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    tl3 tl3Var = zm3Var.K3;
                    if (tl3Var == null || !tl3Var.c()) {
                        nm3 nm3Var = zm3Var.D0;
                        if (nm3Var == null || !nm3Var.n) {
                            aVar = ((e) zm3Var).actionBar;
                            if (aVar.D()) {
                                hm3 hm3Var2 = zm3Var.G0;
                                if (hm3Var2 != null && hm3Var2.getVisibility() == 0) {
                                    hm3 hm3Var3 = zm3Var.G0;
                                    if (hm3Var3.E0) {
                                        hm3Var3.R(false);
                                        break;
                                    }
                                }
                                zm3Var.H3(true);
                                break;
                            } else if (zm3Var.q2 || zm3Var.b3 != 0 || zm3Var.d3 != 0) {
                                zm3Var.finishFragment();
                                break;
                            }
                        } else {
                            nm3Var.setIsEditing(false);
                            zm3Var.l5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) zm3Var).actionBar;
                        if (aVar2.D()) {
                            hm3 hm3Var4 = zm3Var.G0;
                            if (hm3Var4 != null && hm3Var4.getVisibility() == 0) {
                                hm3 hm3Var5 = zm3Var.G0;
                                if (hm3Var5.E0) {
                                    hm3Var5.R(false);
                                    break;
                                }
                            }
                            zm3Var.H3(true);
                            break;
                        } else {
                            zm3Var.K3.a();
                            hm3 hm3Var6 = zm3Var.G0;
                            if (hm3Var6 != null) {
                                hm3Var6.S();
                                break;
                            }
                        }
                    }
                } else {
                    byte b3 = 11;
                    if (i == 1) {
                        if (zm3Var.getParentActivity() != null) {
                            fna.v = true;
                            fna.z();
                            int[] iArr = new int[2];
                            zm3Var.j0.getLocationInWindow(iArr);
                            ((LaunchActivity) zm3Var.getParentActivity()).L0(false, true, (zm3Var.j0.getMeasuredWidth() / 2) + iArr[0], (zm3Var.j0.getMeasuredHeight() / 2) + iArr[1], new ed3(this, b3));
                            zm3Var.getNotificationsController().Y();
                            zm3Var.b3();
                            break;
                        }
                    } else if (i == 3) {
                        zm3Var.s5(true, true, true, false);
                        zm3Var.c0.b(true);
                        break;
                    } else if (i == 11) {
                        zm3Var.M4(zm3Var.I1);
                        break;
                    } else if (i == 109) {
                        wl4 wl4Var = new wl4(zm3Var, arrayList);
                        wl4Var.s1 = new zn2(this, (byte) 28);
                        zm3Var.showDialog(wl4Var);
                        break;
                    } else if (i == 110) {
                        ni7 ni7Var = (ni7) zm3Var.getMessagesController().V0().get(zm3Var.i0[0].h);
                        ArrayList z0 = wl4.z0(zm3Var, ni7Var, arrayList, false, false);
                        if (z0.size() + (ni7Var != null ? ni7Var.i.size() : 0) > 100) {
                            zm3Var.showDialog(qk.K(zm3Var.getParentActivity(), ki6.M0(2131750733, null), ki6.M0(2131750734, null)).a);
                            break;
                        } else {
                            if (!z0.isEmpty()) {
                                ArrayList arrayList3 = ni7Var.i;
                                LongSparseIntArray longSparseIntArray = ni7Var.j;
                                arrayList3.addAll(z0);
                                for (int i3 = 0; i3 < z0.size(); i3++) {
                                    Long l = (Long) z0.get(i3);
                                    ni7Var.h.remove(l);
                                    longSparseIntArray.delete(l.longValue());
                                }
                                if (ni7Var.c()) {
                                    ni7Var.i.clear();
                                }
                                hk4.H0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, longSparseIntArray, false, false, true, false, false, zm3Var, null);
                            }
                            long longValue = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                            UndoView D3 = zm3Var.D3();
                            if (D3 != null) {
                                D3.k(longValue, 21, Integer.valueOf(z0.size()), ni7Var, null, null);
                            }
                            zm3Var.H3(false);
                            break;
                        }
                    } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                        zm3Var.S4(zm3Var.N2, i, true, false, null);
                        break;
                    }
                }
                break;
            case 14:
                hy3 hy3Var = (hy3) obj;
                int i4 = hy3Var.x;
                ArrayList arrayList4 = hy3Var.e;
                int i5 = hy3Var.y;
                if (i == -1) {
                    if (hy3Var.H == null) {
                        hy3Var.k0();
                        break;
                    } else {
                        hy3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && hy3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(wl7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    xl7 messagesStorage = hy3Var.getMessagesStorage();
                    messagesStorage.a.b(new dk7(messagesStorage, i5, arrayList5, (byte) 1));
                    SharedPreferences.Editor edit2 = hy3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j = emb.j(i5, "account");
                    i2 = ((e) hy3Var).currentAccount;
                    edit2.putInt(j, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(hy3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(hy3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(hy3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    ey3 ey3Var = hy3Var.H;
                    if (ey3Var != null) {
                        ey3Var.k();
                        break;
                    } else {
                        hy3Var.k0();
                        break;
                    }
                }
                break;
            case 15:
                if (i == -1) {
                    ((m64) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                ej4 ej4Var = (ej4) obj;
                if (i == -1) {
                    if (ej4Var.h0(true)) {
                        ej4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ej4Var.p0();
                    break;
                }
                break;
            case 17:
                hk4 hk4Var = (hk4) obj;
                if (i == -1) {
                    if (hk4Var.s0(true)) {
                        hk4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    hk4Var.E0();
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
                cz4 cz4Var = (cz4) obj;
                if (i == -1) {
                    Runnable runnable = cz4Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    cz4Var.f((lu6) cz4Var.m0.get(i - 10), false);
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((z35) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((w45) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((y85) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                kd5 kd5Var = (kd5) obj;
                if (i == -1) {
                    if (kd5Var.onBackPressed(true)) {
                        kd5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    kd5Var.k0();
                    break;
                }
                break;
            case 24:
                jj5 jj5Var = (jj5) obj;
                if (i == -1) {
                    if (jj5Var.p0(true)) {
                        jj5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    jj5Var.A0();
                    break;
                }
                break;
            case 25:
                nj5 nj5Var = (nj5) obj;
                if (i == -1) {
                    nj5Var.finishFragment();
                    break;
                } else if (i == 1 && !nj5Var.O) {
                    if (nj5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) nj5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        nm.E3(nj5Var.c);
                        break;
                    } else {
                        nj5Var.O = true;
                        nm.x1(nj5Var.c);
                        nj5Var.c.setEnabled(false);
                        pta ptaVar = nj5Var.w;
                        if (ptaVar != null) {
                            ptaVar.b(true);
                        }
                        if (nj5Var.P.g()) {
                            nj5Var.N = true;
                            break;
                        } else {
                            nj5Var.X = nj5Var.getMessagesController().S(nj5Var.c.getText().toString(), nj5Var.M, null, nj5Var.R, nj5Var.U, nj5Var.W, nj5Var.V, nj5Var.Y, nj5Var);
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (i == -1) {
                    ((rj5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((ck5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((il5) obj).finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((ns5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

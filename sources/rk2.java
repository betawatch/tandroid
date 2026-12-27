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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rk2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rk2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        o3b o3bVar;
        fp3 fp3Var;
        a aVar;
        a aVar2;
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                tk2 tk2Var = (tk2) obj;
                if (i == -1) {
                    if (tk2Var.onBackPressed(true)) {
                        tk2Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    tk2Var.n0();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((as2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((hs2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ts2) obj).finishFragment();
                    break;
                }
                break;
            case 4:
                ht2 ht2Var = ((bt2) obj).n;
                if (i == -1) {
                    if (ht2Var.G1) {
                        ht2Var.dismiss();
                        break;
                    } else {
                        ht2Var.t1.d.j3.O(false);
                        ht2Var.m1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    ht2Var.l1.a(true, true);
                    ht2Var.o0(false);
                    ht2Var.L1 = null;
                    ht2Var.z1.j3.O(true);
                    ht2Var.x1.r.getText().clear();
                    ht2Var.x1.r.requestFocus();
                    an.J3(ht2Var.x1.r);
                    break;
                }
                break;
            case 5:
                ht2 ht2Var2 = ((ct2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", ht2Var2.n1);
                    ht2Var2.s1.presentFragment(new hs2(bundle));
                    ht2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    ht2Var2.k1.a(true, true);
                    ht2Var2.o0(false);
                    TextUtils.isEmpty(ht2Var2.K1);
                    ht2Var2.K1 = null;
                    ht2Var2.y1.h(0L, ht2Var2.n1, 0L, 0L, null, false, null, true);
                    ht2Var2.w1.r.getText().clear();
                    ht2Var2.w1.r.requestFocus();
                    an.J3(ht2Var2.w1.r);
                    break;
                }
                break;
            case 6:
                ht2 ht2Var3 = ((bt2) obj).n;
                if (i == -1) {
                    ht2Var3.t1.d.j3.O(false);
                    ht2Var3.m1.E(0);
                    break;
                }
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    o3bVar = ((e) contactsActivity).simpleActionBar;
                    if (o3bVar.M()) {
                        contactsActivity.p0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    dv6 dv6Var = contactsActivity.d0;
                    int m = dv6Var.m();
                    df dfVar = alertDialog$Builder.a;
                    if (m == 1) {
                        dfVar.V = oo6.M0(2131751473, null);
                        dfVar.X = oo6.M0(2131751474, null);
                    } else {
                        dfVar.V = oo6.G(dv6Var.m(), "DeleteContactsTitle", new Object[0]);
                        dfVar.X = oo6.M0(2131751472, null);
                    }
                    alertDialog$Builder.j(oo6.M0(2131751521, null), new wy2(contactsActivity));
                    alertDialog$Builder.g(oo6.M0(2131752532, null), new xr2((byte) 3));
                    dfVar.show();
                    dfVar.i();
                    break;
                } else if (i == 1) {
                    pwa.H0 = !pwa.H0;
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    edit.putBoolean("sortContactsByName", pwa.H0);
                    edit.apply();
                    contactsActivity.r = pwa.H0;
                    v3b v3bVar = contactsActivity.n;
                    if (v3bVar != null) {
                        an.Q3(v3bVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.i0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(c93.g).withEndAction(new uy2(contactsActivity, b2));
                    contactsActivity.i0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 8:
                if (i == -1) {
                    ((z23) obj).finishFragment();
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
                    ((wd3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((hm3) obj).finishFragment();
                    break;
                }
                break;
            case 13:
                yp3 yp3Var = (yp3) obj;
                ArrayList arrayList = yp3Var.N2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (fp3Var = yp3Var.G0) != null) {
                    HashMap hashMap = fp3Var.F0;
                    yp3 yp3Var2 = fp3Var.P0;
                    if (i != 202) {
                        if (i == 203) {
                            if (fp3Var.O()) {
                                yp3Var2.showDialog(new w09((e) yp3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                fp3Var.p((hh7) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            yp3 yp3Var3 = new yp3(jl4.k(3, "onlySelect", "dialogsType", true));
                            yp3Var3.H2 = new uj9((Object) fp3Var, (byte) 26);
                            yp3Var2.presentFragment(yp3Var3);
                            break;
                        }
                    } else if (yp3Var2 != null && yp3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yp3Var2.getParentActivity());
                        String G = oo6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        df dfVar2 = alertDialog$Builder2.a;
                        dfVar2.V = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) an.X2(oo6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) oo6.M0(2131745883, null));
                        dfVar2.X = spannableStringBuilder;
                        alertDialog$Builder2.g(oo6.M0(2131752532, null), new ku9((byte) 27));
                        alertDialog$Builder2.j(oo6.M0(2131751521, null), new m5a((Object) fp3Var, (Object) arrayList2, (byte) 4));
                        TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                        if (textView != null) {
                            hrd.X(textView, fqd.k7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    qo3 qo3Var = yp3Var.K3;
                    if (qo3Var == null || !qo3Var.c()) {
                        mp3 mp3Var = yp3Var.D0;
                        if (mp3Var == null || !mp3Var.n) {
                            aVar = ((e) yp3Var).actionBar;
                            if (aVar.D()) {
                                fp3 fp3Var2 = yp3Var.G0;
                                if (fp3Var2 != null && fp3Var2.getVisibility() == 0) {
                                    fp3 fp3Var3 = yp3Var.G0;
                                    if (fp3Var3.E0) {
                                        fp3Var3.R(false);
                                        break;
                                    }
                                }
                                yp3Var.H3(true);
                                break;
                            } else if (yp3Var.q2 || yp3Var.b3 != 0 || yp3Var.d3 != 0) {
                                yp3Var.finishFragment();
                                break;
                            }
                        } else {
                            mp3Var.setIsEditing(false);
                            yp3Var.l5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) yp3Var).actionBar;
                        if (aVar2.D()) {
                            fp3 fp3Var4 = yp3Var.G0;
                            if (fp3Var4 != null && fp3Var4.getVisibility() == 0) {
                                fp3 fp3Var5 = yp3Var.G0;
                                if (fp3Var5.E0) {
                                    fp3Var5.R(false);
                                    break;
                                }
                            }
                            yp3Var.H3(true);
                            break;
                        } else {
                            yp3Var.K3.a();
                            fp3 fp3Var6 = yp3Var.G0;
                            if (fp3Var6 != null) {
                                fp3Var6.S();
                                break;
                            }
                        }
                    }
                } else {
                    byte b3 = 11;
                    if (i == 1) {
                        if (yp3Var.getParentActivity() != null) {
                            pwa.v = true;
                            pwa.z();
                            int[] iArr = new int[2];
                            yp3Var.j0.getLocationInWindow(iArr);
                            ((LaunchActivity) yp3Var.getParentActivity()).L0(false, true, (yp3Var.j0.getMeasuredWidth() / 2) + iArr[0], (yp3Var.j0.getMeasuredHeight() / 2) + iArr[1], new ag3(this, b3));
                            yp3Var.getNotificationsController().Y();
                            yp3Var.b3();
                            break;
                        }
                    } else if (i == 3) {
                        yp3Var.s5(true, true, true, false);
                        yp3Var.c0.b(true);
                        break;
                    } else if (i == 11) {
                        yp3Var.M4(yp3Var.I1);
                        break;
                    } else if (i == 109) {
                        pp4 pp4Var = new pp4(yp3Var, arrayList);
                        pp4Var.s1 = new nq2(this, (byte) 28);
                        yp3Var.showDialog(pp4Var);
                        break;
                    } else if (i == 110) {
                        cp7 cp7Var = (cp7) yp3Var.getMessagesController().V0().get(yp3Var.i0[0].h);
                        ArrayList z0 = pp4.z0(yp3Var, cp7Var, arrayList, false, false);
                        if (z0.size() + (cp7Var != null ? cp7Var.i.size() : 0) > 100) {
                            yp3Var.showDialog(dl.K(yp3Var.getParentActivity(), oo6.M0(2131750733, null), oo6.M0(2131750734, null)).a);
                            break;
                        } else {
                            if (!z0.isEmpty()) {
                                ArrayList arrayList3 = cp7Var.i;
                                LongSparseIntArray longSparseIntArray = cp7Var.j;
                                arrayList3.addAll(z0);
                                for (int i3 = 0; i3 < z0.size(); i3++) {
                                    Long l = (Long) z0.get(i3);
                                    cp7Var.h.remove(l);
                                    longSparseIntArray.delete(l.longValue());
                                }
                                if (cp7Var.c()) {
                                    cp7Var.i.clear();
                                }
                                yn4.H0(cp7Var, cp7Var.g, cp7Var.b, cp7Var.c, cp7Var.n, cp7Var.m, cp7Var.h, cp7Var.i, longSparseIntArray, false, false, true, false, false, yp3Var, null);
                            }
                            long longValue = z0.size() == 1 ? ((Long) z0.get(0)).longValue() : 0L;
                            UndoView D3 = yp3Var.D3();
                            if (D3 != null) {
                                D3.k(longValue, 21, Integer.valueOf(z0.size()), cp7Var, null, null);
                            }
                            yp3Var.H3(false);
                            break;
                        }
                    } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                        yp3Var.S4(yp3Var.N2, i, true, false, null);
                        break;
                    }
                }
                break;
            case 14:
                i14 i14Var = (i14) obj;
                int i4 = i14Var.x;
                ArrayList arrayList4 = i14Var.e;
                int i5 = i14Var.y;
                if (i == -1) {
                    if (i14Var.H == null) {
                        i14Var.k0();
                        break;
                    } else {
                        i14Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && i14Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(ls7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    ms7 messagesStorage = i14Var.getMessagesStorage();
                    messagesStorage.a.b(new vq7(messagesStorage, i5, arrayList5, b2));
                    SharedPreferences.Editor edit2 = i14Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String i7 = uwb.i(i5, "account");
                    i2 = ((e) i14Var).currentAccount;
                    edit2.putInt(i7, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(i14Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(i14Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(i14Var.getParentActivity(), appWidgetManager, i5);
                    }
                    e14 e14Var = i14Var.H;
                    if (e14Var != null) {
                        e14Var.f();
                        break;
                    } else {
                        i14Var.k0();
                        break;
                    }
                }
                break;
            case 15:
                if (i == -1) {
                    ((ba4) obj).finishFragment();
                    break;
                }
                break;
            case 16:
                vm4 vm4Var = (vm4) obj;
                if (i == -1) {
                    if (vm4Var.h0(true)) {
                        vm4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    vm4Var.p0();
                    break;
                }
                break;
            case 17:
                yn4 yn4Var = (yn4) obj;
                if (i == -1) {
                    if (yn4Var.s0(true)) {
                        yn4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    yn4Var.E0();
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
                b35 b35Var = (b35) obj;
                if (i == -1) {
                    Runnable runnable = b35Var.c0;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    b35Var.f((v07) b35Var.m0.get(i - 10), false);
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((a85) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((w85) obj).dismiss();
                    break;
                }
                break;
            case 22:
                if (i == -1) {
                    ((ad5) obj).finishFragment();
                    break;
                }
                break;
            case 23:
                mh5 mh5Var = (mh5) obj;
                if (i == -1) {
                    if (mh5Var.onBackPressed(true)) {
                        mh5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    mh5Var.k0();
                    break;
                }
                break;
            case 24:
                to5 to5Var = (to5) obj;
                if (i == -1) {
                    if (to5Var.p0(true)) {
                        to5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    to5Var.A0();
                    break;
                }
                break;
            case 25:
                yo5 yo5Var = (yo5) obj;
                if (i == -1) {
                    yo5Var.finishFragment();
                    break;
                } else if (i == 1 && !yo5Var.O) {
                    if (yo5Var.c.a.length() == 0) {
                        Vibrator vibrator = (Vibrator) yo5Var.getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        an.E3(yo5Var.c);
                        break;
                    } else {
                        yo5Var.O = true;
                        an.x1(yo5Var.c);
                        yo5Var.c.setEnabled(false);
                        r3b r3bVar = yo5Var.w;
                        if (r3bVar != null) {
                            r3bVar.b(true);
                        }
                        if (yo5Var.P.g()) {
                            yo5Var.N = true;
                            break;
                        } else {
                            yo5Var.X = yo5Var.getMessagesController().S(yo5Var.c.getText().toString(), yo5Var.M, null, yo5Var.R, yo5Var.U, yo5Var.W, yo5Var.V, yo5Var.Y, yo5Var);
                            break;
                        }
                    }
                }
                break;
            case 26:
                if (i == -1) {
                    ((dp5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((np5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((uq5) obj).finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((ay5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

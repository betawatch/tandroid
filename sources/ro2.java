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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ro2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ro2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        kqa kqaVar;
        fk3 fk3Var;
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
                    ((to2) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((ap2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((lp2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                aq2 aq2Var = ((up2) obj).n;
                if (i == -1) {
                    if (aq2Var.D1) {
                        aq2Var.dismiss();
                        break;
                    } else {
                        aq2Var.q1.d.g3.O(false);
                        aq2Var.j1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    aq2Var.i1.a(true, true);
                    aq2Var.n0(false);
                    aq2Var.I1 = null;
                    aq2Var.w1.g3.O(true);
                    aq2Var.u1.r.getText().clear();
                    aq2Var.u1.r.requestFocus();
                    gl.F3(aq2Var.u1.r);
                    break;
                }
                break;
            case 4:
                aq2 aq2Var2 = ((vp2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", aq2Var2.k1);
                    aq2Var2.p1.presentFragment(new ap2(bundle));
                    aq2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    aq2Var2.h1.a(true, true);
                    aq2Var2.n0(false);
                    TextUtils.isEmpty(aq2Var2.H1);
                    aq2Var2.H1 = null;
                    aq2Var2.v1.h(0L, aq2Var2.k1, 0L, 0L, null, false, null, true);
                    aq2Var2.t1.r.getText().clear();
                    aq2Var2.t1.r.requestFocus();
                    gl.F3(aq2Var2.t1.r);
                    break;
                }
                break;
            case 5:
                aq2 aq2Var3 = ((up2) obj).n;
                if (i == -1) {
                    aq2Var3.q1.d.g3.O(false);
                    aq2Var3.j1.E(0);
                    break;
                }
                break;
            case 6:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    kqaVar = ((e) contactsActivity).simpleActionBar;
                    if (kqaVar.N()) {
                        contactsActivity.h0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    gl6 gl6Var = contactsActivity.a0;
                    int m = gl6Var.m();
                    hd hdVar = alertDialog$Builder.a;
                    if (m == 1) {
                        hdVar.S = ve6.M0(2131751507, null);
                        hdVar.U = ve6.M0(2131751508, null);
                    } else {
                        hdVar.S = ve6.G(gl6Var.m(), "DeleteContactsTitle", new Object[0]);
                        hdVar.U = ve6.M0(2131751506, null);
                    }
                    alertDialog$Builder.j(ve6.M0(2131751555, null), new jv2(contactsActivity));
                    alertDialog$Builder.g(ve6.M0(2131752562, null), new kv2((byte) 0));
                    hdVar.show();
                    hdVar.h();
                    break;
                } else if (i == 1) {
                    vja.H0 = !vja.H0;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    edit.putBoolean("sortContactsByName", vja.H0);
                    edit.apply();
                    contactsActivity.r = vja.H0;
                    rqa rqaVar = contactsActivity.n;
                    if (rqaVar != null) {
                        gl.M3(rqaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(q53.g).withEndAction(new hv2(contactsActivity, b3));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((oz2) obj).finishFragment();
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
                    ((ga3) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((gh3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                yk3 yk3Var = (yk3) obj;
                ArrayList arrayList = yk3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (fk3Var = yk3Var.D0) != null) {
                    HashMap hashMap = fk3Var.C0;
                    yk3 yk3Var2 = fk3Var.M0;
                    if (i != 202) {
                        if (i == 203) {
                            if (fk3Var.O()) {
                                yk3Var2.showDialog(new np8((e) yk3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                fk3Var.w((a87) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            yk3 yk3Var3 = new yk3(of4.j(3, "onlySelect", "dialogsType", true));
                            yk3Var3.E2 = new fg9(fk3Var, (byte) 23);
                            yk3Var2.presentFragment(yk3Var3);
                            break;
                        }
                    } else if (yk3Var2 != null && yk3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(yk3Var2.getParentActivity());
                        String G = ve6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.S = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) gl.T2(ve6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) ve6.M0(2131746038, null));
                        hdVar2.U = spannableStringBuilder;
                        alertDialog$Builder2.g(ve6.M0(2131752562, null), new dw9((byte) 18));
                        alertDialog$Builder2.j(ve6.M0(2131751555, null), new t1a(fk3Var, arrayList2, b2));
                        TextView textView = (TextView) alertDialog$Builder2.o().c(-1);
                        if (textView != null) {
                            aub.X(textView, ctb.q7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    qj3 qj3Var = yk3Var.H3;
                    if (qj3Var == null || !qj3Var.c()) {
                        mk3 mk3Var = yk3Var.A0;
                        if (mk3Var == null || !mk3Var.n) {
                            aVar = ((e) yk3Var).actionBar;
                            if (aVar.C()) {
                                fk3 fk3Var2 = yk3Var.D0;
                                if (fk3Var2 != null && fk3Var2.getVisibility() == 0) {
                                    fk3 fk3Var3 = yk3Var.D0;
                                    if (fk3Var3.B0) {
                                        fk3Var3.R(false);
                                        break;
                                    }
                                }
                                yk3Var.z3(true);
                                break;
                            } else if (yk3Var.n2 || yk3Var.Y2 != 0 || yk3Var.a3 != 0) {
                                yk3Var.finishFragment();
                                break;
                            }
                        } else {
                            mk3Var.setIsEditing(false);
                            yk3Var.c5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) yk3Var).actionBar;
                        if (aVar2.C()) {
                            fk3 fk3Var4 = yk3Var.D0;
                            if (fk3Var4 != null && fk3Var4.getVisibility() == 0) {
                                fk3 fk3Var5 = yk3Var.D0;
                                if (fk3Var5.B0) {
                                    fk3Var5.R(false);
                                    break;
                                }
                            }
                            yk3Var.z3(true);
                            break;
                        } else {
                            yk3Var.H3.a();
                            fk3 fk3Var6 = yk3Var.D0;
                            if (fk3Var6 != null) {
                                fk3Var6.S();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (yk3Var.getParentActivity() != null) {
                        vja.w = true;
                        vja.x();
                        int[] iArr = new int[2];
                        yk3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) yk3Var.getParentActivity()).K0(false, true, (yk3Var.g0.getMeasuredWidth() / 2) + iArr[0], (yk3Var.g0.getMeasuredHeight() / 2) + iArr[1], new ie3(this, (byte) 7));
                        yk3Var.getNotificationsController().Y();
                        yk3Var.T2();
                        break;
                    }
                } else if (i == 3) {
                    yk3Var.j5(true, true, true, false);
                    yk3Var.Z.b(true);
                    break;
                } else if (i == 11) {
                    yk3Var.D4(yk3Var.F1);
                    break;
                } else if (i == 109) {
                    cj4 cj4Var = new cj4(yk3Var, arrayList);
                    cj4Var.p1 = new ku2(this, (byte) 26);
                    yk3Var.showDialog(cj4Var);
                    break;
                } else if (i == 110) {
                    lf7 lf7Var = (lf7) yk3Var.getMessagesController().T0().get(yk3Var.f0[0].h);
                    ArrayList y0 = cj4.y0(yk3Var, lf7Var, arrayList, false, false);
                    if (y0.size() + (lf7Var != null ? lf7Var.i.size() : 0) > 100) {
                        yk3Var.showDialog(ij.K(yk3Var.getParentActivity(), ve6.M0(2131750767, null), ve6.M0(2131750768, null)).a);
                        break;
                    } else {
                        if (!y0.isEmpty()) {
                            ArrayList arrayList3 = lf7Var.i;
                            LongSparseIntArray longSparseIntArray = lf7Var.j;
                            arrayList3.addAll(y0);
                            for (int i3 = 0; i3 < y0.size(); i3++) {
                                Long l = (Long) y0.get(i3);
                                lf7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (lf7Var.c()) {
                                lf7Var.i.clear();
                            }
                            mh4.y0(lf7Var, lf7Var.g, lf7Var.b, lf7Var.c, lf7Var.n, lf7Var.m, lf7Var.h, lf7Var.i, longSparseIntArray, false, false, true, false, false, yk3Var, null);
                        }
                        long longValue = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        UndoView v3 = yk3Var.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(y0.size()), lf7Var, null, null);
                        }
                        yk3Var.z3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    yk3Var.J4(yk3Var.K2, i, true, false, null);
                    break;
                }
                break;
            case 13:
                cw3 cw3Var = (cw3) obj;
                int i4 = cw3Var.x;
                ArrayList arrayList4 = cw3Var.e;
                int i5 = cw3Var.y;
                if (i == -1) {
                    if (cw3Var.E == null) {
                        cw3Var.b0();
                        break;
                    } else {
                        cw3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && cw3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(ui7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    vi7 messagesStorage = cw3Var.getMessagesStorage();
                    messagesStorage.a.c(new oh7(messagesStorage, i5, arrayList5, b3));
                    SharedPreferences.Editor edit2 = cw3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String j = mm9.j(i5, "account");
                    i2 = ((e) cw3Var).currentAccount;
                    edit2.putInt(j, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(cw3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(cw3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(cw3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    yv3 yv3Var = cw3Var.E;
                    if (yv3Var != null) {
                        yv3Var.l();
                        break;
                    } else {
                        cw3Var.b0();
                        break;
                    }
                }
                break;
            case 14:
                if (i == -1) {
                    ((q44) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                ig4 ig4Var = (ig4) obj;
                if (i == -1) {
                    if (ig4Var.Y(true)) {
                        ig4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ig4Var.g0();
                    break;
                }
                break;
            case 16:
                mh4 mh4Var = (mh4) obj;
                if (i == -1) {
                    if (mh4Var.j0(true)) {
                        mh4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    mh4Var.v0();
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
                zv4 zv4Var = (zv4) obj;
                if (i == -1) {
                    Runnable runnable = zv4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    zv4Var.f((ir6) zv4Var.j0.get(i - 10), false);
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((qz4) obj).dismiss();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((n05) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((c45) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                p85 p85Var = (p85) obj;
                if (i == -1) {
                    if (p85Var.onBackPressed(true)) {
                        p85Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    p85Var.b0();
                    break;
                }
                break;
            case 23:
                sf5 sf5Var = (sf5) obj;
                if (i == -1) {
                    if (sf5Var.g0(true)) {
                        sf5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    sf5Var.r0();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((yf5) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((dg5) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((ng5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((uh5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                oj5 oj5Var = (oj5) obj;
                if (i == -1) {
                    aVar3 = ((e) oj5Var).actionBar;
                    if (aVar3.C()) {
                        aVar4 = ((e) oj5Var).actionBar;
                        aVar4.B();
                        oj5Var.w.clear();
                        gl.e0(oj5Var.a, new mm0((byte) 16));
                        break;
                    } else {
                        oj5Var.finishFragment();
                        break;
                    }
                }
                break;
            default:
                if (i == -1) {
                    ((ap5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

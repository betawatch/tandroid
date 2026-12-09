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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class op2 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ op2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6
    public final void b(int i) {
        xta xtaVar;
        il3 il3Var;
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
                    ((qp2) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((xp2) obj).finishFragment();
                    break;
                }
                break;
            case 2:
                if (i == -1) {
                    ((iq2) obj).finishFragment();
                    break;
                }
                break;
            case 3:
                xq2 xq2Var = ((rq2) obj).n;
                if (i == -1) {
                    if (xq2Var.D1) {
                        xq2Var.dismiss();
                        break;
                    } else {
                        xq2Var.q1.d.h3.O(false);
                        xq2Var.j1.E(0);
                        break;
                    }
                } else if (i == 3) {
                    xq2Var.i1.a(true, true);
                    xq2Var.n0(false);
                    xq2Var.I1 = null;
                    xq2Var.w1.h3.O(true);
                    xq2Var.u1.r.getText().clear();
                    xq2Var.u1.r.requestFocus();
                    bm.H3(xq2Var.u1.r);
                    break;
                }
                break;
            case 4:
                xq2 xq2Var2 = ((sq2) obj).r;
                if (i == 2) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("community_id", xq2Var2.k1);
                    xq2Var2.p1.presentFragment(new xp2(bundle));
                    xq2Var2.dismiss();
                    break;
                } else if (i == 3) {
                    xq2Var2.h1.a(true, true);
                    xq2Var2.n0(false);
                    TextUtils.isEmpty(xq2Var2.H1);
                    xq2Var2.H1 = null;
                    xq2Var2.v1.h(0L, xq2Var2.k1, 0L, 0L, null, false, null, true);
                    xq2Var2.t1.r.getText().clear();
                    xq2Var2.t1.r.requestFocus();
                    bm.H3(xq2Var2.t1.r);
                    break;
                }
                break;
            case 5:
                xq2 xq2Var3 = ((rq2) obj).n;
                if (i == -1) {
                    xq2Var3.q1.d.h3.O(false);
                    xq2Var3.j1.E(0);
                    break;
                }
                break;
            case 6:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                if (i == -1) {
                    xtaVar = ((e) contactsActivity).simpleActionBar;
                    if (xtaVar.M()) {
                        contactsActivity.h0();
                        break;
                    } else {
                        contactsActivity.finishFragment();
                        break;
                    }
                } else if (i == 100) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, contactsActivity.getResourceProvider(), contactsActivity.getParentActivity());
                    wn6 wn6Var = contactsActivity.a0;
                    int m = wn6Var.m();
                    de deVar = alertDialog$Builder.a;
                    if (m == 1) {
                        deVar.S = kh6.M0(2131751508, null);
                        deVar.U = kh6.M0(2131751509, null);
                    } else {
                        deVar.S = kh6.G(wn6Var.m(), "DeleteContactsTitle", new Object[0]);
                        deVar.U = kh6.M0(2131751507, null);
                    }
                    alertDialog$Builder.j(kh6.M0(2131751556, null), new mw2(contactsActivity));
                    alertDialog$Builder.g(kh6.M0(2131752563, null), new nw2((byte) 0));
                    deVar.show();
                    deVar.i();
                    break;
                } else if (i == 1) {
                    bna.G0 = !bna.G0;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    edit.putBoolean("sortContactsByName", bna.G0);
                    edit.apply();
                    contactsActivity.r = bna.G0;
                    eua euaVar = contactsActivity.n;
                    if (euaVar != null) {
                        bm.O3(euaVar.getIconView(), contactsActivity.r ? R.drawable.msg_contacts_time : R.drawable.msg_contacts_name);
                    }
                    ViewPropertyAnimator viewPropertyAnimator = contactsActivity.f0;
                    if (viewPropertyAnimator != null) {
                        viewPropertyAnimator.cancel();
                    }
                    contactsActivity.a.b();
                    ViewPropertyAnimator withEndAction = contactsActivity.d.animate().alpha(0.0f).setDuration(120L).setInterpolator(t63.g).withEndAction(new kw2(contactsActivity, b2));
                    contactsActivity.f0 = withEndAction;
                    withEndAction.start();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((r03) obj).finishFragment();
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
                    ((jb3) obj).finishFragment();
                    break;
                }
                break;
            case 11:
                if (i == -1) {
                    ((li3) obj).finishFragment();
                    break;
                }
                break;
            case 12:
                bm3 bm3Var = (bm3) obj;
                ArrayList arrayList = bm3Var.K2;
                if ((i == 201 || i == 200 || i == 202 || i == 203) && (il3Var = bm3Var.D0) != null) {
                    HashMap hashMap = il3Var.C0;
                    bm3 bm3Var2 = il3Var.M0;
                    if (i != 202) {
                        if (i == 203) {
                            if (il3Var.O()) {
                                bm3Var2.showDialog(new ys8((e) bm3Var2, 2, true));
                                break;
                            }
                        } else if (i == 200) {
                            if (hashMap.size() == 1) {
                                il3Var.r((pa7) hashMap.values().iterator().next());
                                break;
                            }
                        } else if (i == 201) {
                            bm3 bm3Var3 = new bm3(bh4.j(3, "onlySelect", "dialogsType", true));
                            bm3Var3.E2 = new qj9(il3Var, (byte) 23);
                            bm3Var2.presentFragment(bm3Var3);
                            break;
                        }
                    } else if (bm3Var2 != null && bm3Var2.getParentActivity() != null) {
                        ArrayList arrayList2 = new ArrayList(hashMap.values());
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(bm3Var2.getParentActivity());
                        String G = kh6.G(hashMap.size(), "RemoveDocumentsTitle", new Object[0]);
                        de deVar2 = alertDialog$Builder2.a;
                        deVar2.S = G;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) bm.V2(kh6.G(hashMap.size(), "RemoveDocumentsMessage", new Object[0]))).append((CharSequence) "\n\n").append((CharSequence) kh6.M0(2131745985, null));
                        deVar2.U = spannableStringBuilder;
                        alertDialog$Builder2.g(kh6.M0(2131752563, null), new gx9((byte) 21));
                        alertDialog$Builder2.j(kh6.M0(2131751556, null), new gg8((Object) il3Var, (Object) arrayList2, (byte) 29));
                        TextView textView = (TextView) alertDialog$Builder2.o().d(-1);
                        if (textView != null) {
                            lxb.X(textView, nwb.q7, null);
                            break;
                        }
                    }
                } else if (i == -1) {
                    tk3 tk3Var = bm3Var.H3;
                    if (tk3Var == null || !tk3Var.c()) {
                        pl3 pl3Var = bm3Var.A0;
                        if (pl3Var == null || !pl3Var.n) {
                            aVar = ((e) bm3Var).actionBar;
                            if (aVar.C()) {
                                il3 il3Var2 = bm3Var.D0;
                                if (il3Var2 != null && il3Var2.getVisibility() == 0) {
                                    il3 il3Var3 = bm3Var.D0;
                                    if (il3Var3.B0) {
                                        il3Var3.R(false);
                                        break;
                                    }
                                }
                                bm3Var.z3(true);
                                break;
                            } else if (bm3Var.n2 || bm3Var.Y2 != 0 || bm3Var.a3 != 0) {
                                bm3Var.finishFragment();
                                break;
                            }
                        } else {
                            pl3Var.setIsEditing(false);
                            bm3Var.d5(false);
                            break;
                        }
                    } else {
                        aVar2 = ((e) bm3Var).actionBar;
                        if (aVar2.C()) {
                            il3 il3Var4 = bm3Var.D0;
                            if (il3Var4 != null && il3Var4.getVisibility() == 0) {
                                il3 il3Var5 = bm3Var.D0;
                                if (il3Var5.B0) {
                                    il3Var5.R(false);
                                    break;
                                }
                            }
                            bm3Var.z3(true);
                            break;
                        } else {
                            bm3Var.H3.a();
                            il3 il3Var6 = bm3Var.D0;
                            if (il3Var6 != null) {
                                il3Var6.S();
                                break;
                            }
                        }
                    }
                } else if (i == 1) {
                    if (bm3Var.getParentActivity() != null) {
                        bna.w = true;
                        bna.x();
                        int[] iArr = new int[2];
                        bm3Var.g0.getLocationInWindow(iArr);
                        ((LaunchActivity) bm3Var.getParentActivity()).K0(false, true, (bm3Var.g0.getMeasuredWidth() / 2) + iArr[0], (bm3Var.g0.getMeasuredHeight() / 2) + iArr[1], new ed3(this, (byte) 9));
                        bm3Var.getNotificationsController().Y();
                        bm3Var.T2();
                        break;
                    }
                } else if (i == 3) {
                    bm3Var.k5(true, true, true, false);
                    bm3Var.Z.b(true);
                    break;
                } else if (i == 11) {
                    bm3Var.E4(bm3Var.F1);
                    break;
                } else if (i == 109) {
                    mk4 mk4Var = new mk4(bm3Var, arrayList);
                    mk4Var.p1 = new nv2(this, (byte) 27);
                    bm3Var.showDialog(mk4Var);
                    break;
                } else if (i == 110) {
                    di7 di7Var = (di7) bm3Var.getMessagesController().T0().get(bm3Var.f0[0].h);
                    ArrayList y0 = mk4.y0(bm3Var, di7Var, arrayList, false, false);
                    if (y0.size() + (di7Var != null ? di7Var.i.size() : 0) > 100) {
                        bm3Var.showDialog(dk.K(bm3Var.getParentActivity(), kh6.M0(2131750768, null), kh6.M0(2131750769, null)).a);
                        break;
                    } else {
                        if (!y0.isEmpty()) {
                            ArrayList arrayList3 = di7Var.i;
                            LongSparseIntArray longSparseIntArray = di7Var.j;
                            arrayList3.addAll(y0);
                            for (int i3 = 0; i3 < y0.size(); i3++) {
                                Long l = (Long) y0.get(i3);
                                di7Var.h.remove(l);
                                longSparseIntArray.delete(l.longValue());
                            }
                            if (di7Var.c()) {
                                di7Var.i.clear();
                            }
                            zi4.z0(di7Var, di7Var.g, di7Var.b, di7Var.c, di7Var.n, di7Var.m, di7Var.h, di7Var.i, longSparseIntArray, false, false, true, false, false, bm3Var, null);
                        }
                        long longValue = y0.size() == 1 ? ((Long) y0.get(0)).longValue() : 0L;
                        UndoView v3 = bm3Var.v3();
                        if (v3 != null) {
                            v3.k(longValue, 21, Integer.valueOf(y0.size()), di7Var, null, null);
                        }
                        bm3Var.z3(false);
                        break;
                    }
                } else if (i == 100 || i == 101 || i == 102 || i == 103 || i == 104 || i == 105 || i == 106 || i == 107 || i == 108) {
                    bm3Var.K4(bm3Var.K2, i, true, false, null);
                    break;
                }
                break;
            case 13:
                fx3 fx3Var = (fx3) obj;
                int i4 = fx3Var.x;
                ArrayList arrayList4 = fx3Var.e;
                int i5 = fx3Var.y;
                if (i == -1) {
                    if (fx3Var.E == null) {
                        fx3Var.c0();
                        break;
                    } else {
                        fx3Var.finishFragment();
                        break;
                    }
                } else if (i == 1 && fx3Var.getParentActivity() != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (int i6 = 0; i6 < arrayList4.size(); i6++) {
                        arrayList5.add(ll7.a(((Long) arrayList4.get(i6)).longValue(), 0L));
                    }
                    ml7 messagesStorage = fx3Var.getMessagesStorage();
                    messagesStorage.a.b(new ik7(messagesStorage, i5, arrayList5, b2));
                    SharedPreferences.Editor edit2 = fx3Var.getParentActivity().getSharedPreferences("shortcut_widget", 0).edit();
                    String k = op9.k(i5, "account");
                    i2 = ((e) fx3Var).currentAccount;
                    edit2.putInt(k, i2);
                    edit2.putInt(TeXSymbolParser.TYPE_ATTR + i5, i4);
                    edit2.commit();
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(fx3Var.getParentActivity());
                    if (i4 == 0) {
                        ChatsWidgetProvider.a(fx3Var.getParentActivity(), appWidgetManager, i5);
                    } else {
                        ContactsWidgetProvider.a(fx3Var.getParentActivity(), appWidgetManager, i5);
                    }
                    bx3 bx3Var = fx3Var.E;
                    if (bx3Var != null) {
                        bx3Var.f();
                        break;
                    } else {
                        fx3Var.c0();
                        break;
                    }
                }
                break;
            case 14:
                if (i == -1) {
                    ((t54) obj).finishFragment();
                    break;
                }
                break;
            case 15:
                vh4 vh4Var = (vh4) obj;
                if (i == -1) {
                    if (vh4Var.Z(true)) {
                        vh4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    vh4Var.h0();
                    break;
                }
                break;
            case 16:
                zi4 zi4Var = (zi4) obj;
                if (i == -1) {
                    if (zi4Var.k0(true)) {
                        zi4Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    zi4Var.w0();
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
                mx4 mx4Var = (mx4) obj;
                if (i == -1) {
                    Runnable runnable = mx4Var.W;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else if (i >= 10) {
                    mx4Var.f((xt6) mx4Var.j0.get(i - 10), false);
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((d25) obj).dismiss();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((a35) obj).dismiss();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((p65) obj).finishFragment();
                    break;
                }
                break;
            case 22:
                db5 db5Var = (db5) obj;
                if (i == -1) {
                    if (db5Var.onBackPressed(true)) {
                        db5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    db5Var.c0();
                    break;
                }
                break;
            case 23:
                ei5 ei5Var = (ei5) obj;
                if (i == -1) {
                    if (ei5Var.h0(true)) {
                        ei5Var.finishFragment();
                        break;
                    }
                } else if (i == 1) {
                    ei5Var.s0();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((ki5) obj).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((pi5) obj).finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((aj5) obj).finishFragment();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((hk5) obj).finishFragment();
                    break;
                }
                break;
            case 28:
                bm5 bm5Var = (bm5) obj;
                if (i == -1) {
                    aVar3 = ((e) bm5Var).actionBar;
                    if (aVar3.C()) {
                        aVar4 = ((e) bm5Var).actionBar;
                        aVar4.B();
                        bm5Var.w.clear();
                        bm.e0(bm5Var.a, new jn0((byte) 16));
                        break;
                    } else {
                        bm5Var.finishFragment();
                        break;
                    }
                }
                break;
            default:
                if (i == -1) {
                    ((nr5) obj).finishFragment();
                    break;
                }
                break;
        }
    }
}

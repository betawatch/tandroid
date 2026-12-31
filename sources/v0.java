// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, z77 z77Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = z77Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((yjf) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((bh2) view).c(z, true);
                break;
            case 3:
                ((wu1) obj).w8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                s12 s12Var = ((ChatAttachAlertPhotoLayout) obj).d;
                s12Var.j2.getActionBarMenuOnItemClick().b(i2);
                s12Var.k2.x(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                o44 o44Var = (o44) obj;
                if (o44Var.n != null && i2 != o44Var.s) {
                    aff affVar = o44Var.r;
                    if (affVar != null) {
                        affVar.A = i2;
                    }
                    o44Var.b(i2, true);
                    o44Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ib4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                mc4 mc4Var = (mc4) obj;
                kc4 kc4Var = mc4Var.O;
                if (kc4Var != null && i2 < kc4Var.l.size()) {
                    ((gc4) mc4Var.O.l.get(i2)).getClass();
                    ((gc4) mc4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((uc5) obj).k1.x(i2, true);
                break;
            case 10:
                uc5 uc5Var = (uc5) ((uw) obj).d;
                uc5Var.y0(i2);
                uc5Var.dismiss();
                break;
            case 11:
                hn6 hn6Var = (hn6) obj;
                if (!hn6Var.c.q() && !hn6Var.c.L) {
                    int u0 = hn6Var.u0(i2);
                    if (hn6Var.c.getCurrentPosition() == u0) {
                        Object j0 = hn6Var.j0();
                        if (j0 instanceof gn6) {
                            ((gn6) j0).v();
                            break;
                        }
                    } else {
                        hn6Var.B0(u0, true);
                        hn6Var.c.C(u0);
                        break;
                    }
                }
                break;
            case 12:
                ((jq6) obj).V.m1(i2 + 8);
                break;
            case 13:
                kdb kdbVar = (kdb) obj;
                boolean contains = kdbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = kdbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    kdbVar.e.remove(Integer.valueOf(i2));
                }
                pm.e0(kdbVar.b, new i87(kdbVar, (byte) 3));
                break;
            case 14:
                ((rq7) obj).E1(i2);
                break;
            case 15:
                b18 b18Var = (b18) obj;
                if (b18Var.e.getAdapter() instanceof u24) {
                    w34 w34Var = ((u24) b18Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !w34Var.A1) {
                        if (i2 == 0 && w34Var.z1) {
                            w34Var.N(true, true, false);
                            break;
                        }
                    } else {
                        w34Var.N(true, false, i2 == 1);
                        break;
                    }
                }
                b18Var.e.x(i2, false);
                break;
            case 16:
                ad8 ad8Var = (ad8) obj;
                o8 o8Var = ad8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    ad8Var.O.d(true);
                }
                if (i2 == 0) {
                    sk.J(ad8Var.getParentActivity(), ad8Var.L.a(), new wc8(ad8Var, (byte) 4));
                    break;
                } else {
                    ad8Var.f0(ad8Var.b, ad8Var.c, true, 0);
                    ad8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                pe8 pe8Var = (pe8) obj;
                o8 o8Var2 = pe8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    pe8Var.q0.d(true);
                }
                if (i2 == 0) {
                    sk.J(pe8Var.getParentActivity(), pe8Var.Y.a(), new he8(pe8Var, b2));
                    break;
                } else {
                    pe8Var.q0(0, true);
                    break;
                }
                break;
            case 18:
                z77 z77Var = (z77) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    pm.h3(new bb7((Object) hba.B(i2), z77.E0(z77Var.k), z77Var.j1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((ct8) obj).b.x(i2, true);
                break;
            case 20:
                itf itfVar = (itf) obj;
                if (itfVar.b0 == null && view.getAlpha() != 0.0f) {
                    itfVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    dv8 dv8Var = profileActivity.R;
                    if (!dv8Var.r1) {
                        if (tla.A0(dv8Var.getClosestTab())) {
                            dv8 dv8Var2 = profileActivity.R;
                            profileActivity.R.b1(dv8Var2.z1(dv8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().p5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            neb D = neb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new tv8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new gq8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (tla.A0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    dv8 dv8Var3 = profileActivity.R;
                    int z1 = dv8Var3.z1(dv8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(z1, a);
                    q71 q71Var = profileActivity.M5;
                    if (q71Var != null) {
                        q71Var.run();
                        profileActivity.M5 = null;
                    }
                    c41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<z77> actionModeSelected = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            e0d e0dVar = actionModeSelected.valueAt(i4).l;
                            if (e0dVar != null) {
                                arrayList2.add(e0dVar);
                            }
                        }
                    }
                    profileActivity.R.E(false);
                    if (!arrayList2.isEmpty()) {
                        bb7 bb7Var = new bb7((Object) profileActivity, a, z1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(z1, a, arrayList2);
                        j41.b0(profileActivity).K(R.raw.chats_archived, pm.X2(rf6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), rf6.M0(2131743298, null), bb7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    q71 q71Var2 = profileActivity.M5;
                    if (q71Var2 != null) {
                        q71Var2.run();
                        profileActivity.M5 = null;
                    }
                    c41.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<z77> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            e0d e0dVar2 = actionModeSelected2.valueAt(i5).l;
                            if (e0dVar2 != null) {
                                arrayList3.add(e0dVar2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.R.E(false);
                    if (z3) {
                        profileActivity.R.m1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            e0d e0dVar3 = (e0d) arrayList3.get(i6);
                            zArr2[i6] = e0dVar3.pinned;
                            e0dVar3.pinned = z3;
                        }
                        profileActivity.getMessagesController().S1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.M5 = new q71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        fd7 fd7Var = new fd7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? j41.b0(profileActivity).L(R.raw.contact_check, rf6.G(i, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743298, null), fd7Var).j() : j41.b0(profileActivity).J(R.raw.chats_archived, rf6.G(i, "StoryArchived", new Object[0]), rf6.M0(2131743298, null), 5000, false, fd7Var).j()).w = new as8(profileActivity, zArr3, (byte) 16);
                        break;
                    }
                }
                break;
            case 22:
                r49 r49Var = ((c49) obj).h;
                va5 va5Var = r49Var.d;
                ArrayList arrayList4 = r49Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    r49Var.w = true;
                    r49Var.h.a(i2, true);
                    int i7 = ((a49) arrayList4.get(i2)).d;
                    int K0 = va5Var.K0();
                    if ((va5Var.m(i7) != null || Math.abs(i7 - K0) <= r49Var.r * 9) && oia.c()) {
                        u39 u39Var = new u39(r49Var.getContext());
                        u39Var.a = ((a49) arrayList4.get(i2)).d;
                        va5Var.v0(u39Var);
                        break;
                    } else {
                        r49Var.c.I0();
                        vz6 vz6Var = r49Var.f;
                        vz6Var.b = K0 < i7 ? 0 : 1;
                        vz6Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                ik ikVar = (ik) obj;
                EditTextBoldCursor editTextBoldCursor = ikVar.l1;
                pm.x1(editTextBoldCursor);
                ikVar.m1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                ikVar.dismiss();
                break;
            case 24:
                ((zk9) obj).T.h4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                hua huaVar = ((iua) obj).d2;
                int i9 = hua.w;
                huaVar.a(i2);
                break;
            case 27:
                ((hua) obj).a(i2);
                break;
            default:
                t4b t4bVar = (t4b) obj;
                t4bVar.l0.C(i2);
                t4bVar.w0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}

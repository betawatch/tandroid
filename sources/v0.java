// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, qh7 qh7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = qh7Var;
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
                ((cxc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((hl2) view).c(z, true);
                break;
            case 3:
                ((wx1) obj).t8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                y42 y42Var = ((ChatAttachAlertPhotoLayout) obj).d;
                y42Var.j2.getActionBarMenuOnItemClick().b(i2);
                y42Var.k2.y(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                fa4 fa4Var = (fa4) obj;
                if (fa4Var.n != null && i2 != fa4Var.s) {
                    yrc yrcVar = fa4Var.r;
                    if (yrcVar != null) {
                        yrcVar.A = i2;
                    }
                    fa4Var.b(i2, true);
                    fa4Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((gh4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ki4 ki4Var = (ki4) obj;
                ii4 ii4Var = ki4Var.O;
                if (ii4Var != null && i2 < ii4Var.l.size()) {
                    ((ei4) ki4Var.O.l.get(i2)).getClass();
                    ((ei4) ki4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((rk5) obj).k1.x(i2, true);
                break;
            case 10:
                rk5 rk5Var = (rk5) ((pn5) obj).d;
                rk5Var.A0(i2);
                rk5Var.dismiss();
                break;
            case 11:
                pw6 pw6Var = (pw6) obj;
                if (!pw6Var.c.s() && !pw6Var.c.L) {
                    int v0 = pw6Var.v0(i2);
                    if (pw6Var.c.getCurrentPosition() == v0) {
                        Object j0 = pw6Var.j0();
                        if (j0 instanceof ow6) {
                            ((ow6) j0).y();
                            break;
                        }
                    } else {
                        pw6Var.C0(v0, true);
                        pw6Var.c.E(v0);
                        break;
                    }
                }
                break;
            case 12:
                ((qz6) obj).V.l1(i2 + 8);
                break;
            case 13:
                qtb qtbVar = (qtb) obj;
                boolean contains = qtbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = qtbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    qtbVar.e.remove(Integer.valueOf(i2));
                }
                cn.e0(qtbVar.b, new bi7(qtbVar, (byte) 3));
                break;
            case 14:
                ((o08) obj).E1(i2);
                break;
            case 15:
                qa8 qa8Var = (qa8) obj;
                if (qa8Var.e.getAdapter() instanceof h84) {
                    n94 n94Var = ((h84) qa8Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !n94Var.A1) {
                        if (i2 == 0 && n94Var.z1) {
                            n94Var.O(true, true, false);
                            break;
                        }
                    } else {
                        n94Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                qa8Var.e.x(i2, false);
                break;
            case 16:
                rn8 rn8Var = (rn8) obj;
                o8 o8Var = rn8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    rn8Var.O.d(true);
                }
                if (i2 == 0) {
                    el.J(rn8Var.getParentActivity(), rn8Var.L.a(), new nn8(rn8Var, (byte) 4));
                    break;
                } else {
                    rn8Var.h0(rn8Var.b, rn8Var.c, true, 0);
                    rn8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                gp8 gp8Var = (gp8) obj;
                o8 o8Var2 = gp8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    gp8Var.q0.d(true);
                }
                if (i2 == 0) {
                    el.J(gp8Var.getParentActivity(), gp8Var.Y.a(), new yo8(gp8Var, b2));
                    break;
                } else {
                    gp8Var.q0(0, true);
                    break;
                }
                break;
            case 18:
                qh7 qh7Var = (qh7) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    cn.g3(new vk7((Object) epa.B(i2), qh7.E0(qh7Var.k), qh7Var.i1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((e49) obj).b.x(i2, true);
                break;
            case 20:
                b6d b6dVar = (b6d) obj;
                if (b6dVar.b0 == null && view.getAlpha() != 0.0f) {
                    b6dVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    g69 g69Var = profileActivity.R;
                    if (!g69Var.r1) {
                        if (a1b.z0(g69Var.getClosestTab())) {
                            g69 g69Var2 = profileActivity.R;
                            profileActivity.R.a1(g69Var2.y1(g69Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().q5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            uub D = uub.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new q79(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new a19((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (a1b.z0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    g69 g69Var3 = profileActivity.R;
                    int y1 = g69Var3.y1(g69Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(y1, a);
                    k91 k91Var = profileActivity.M5;
                    if (k91Var != null) {
                        k91Var.run();
                        profileActivity.M5 = null;
                    }
                    u51.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<qh7> actionModeSelected = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.R.E(false);
                    if (!arrayList2.isEmpty()) {
                        vk7 vk7Var = new vk7((Object) profileActivity, a, y1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(y1, a, arrayList2);
                        b61.b0(profileActivity).K(R.raw.chats_archived, cn.W2(uo6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), uo6.M0(2131743334, null), vk7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    k91 k91Var2 = profileActivity.M5;
                    if (k91Var2 != null) {
                        k91Var2.run();
                        profileActivity.M5 = null;
                    }
                    u51.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<qh7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i5).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.R.E(false);
                    if (z3) {
                        profileActivity.R.l1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().S1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.M5 = new k91((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        dn7 dn7Var = new dn7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? b61.b0(profileActivity).L(R.raw.contact_check, uo6.G(i, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743334, null), dn7Var).j() : b61.b0(profileActivity).J(R.raw.chats_archived, uo6.G(i, "StoryArchived", new Object[0]), uo6.M0(2131743334, null), 5000, false, dn7Var).j()).w = new x39(profileActivity, zArr3, (byte) 12);
                        break;
                    }
                }
                break;
            case 22:
                lg9 lg9Var = ((wf9) obj).h;
                wh5 wh5Var = lg9Var.d;
                ArrayList arrayList4 = lg9Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    lg9Var.w = true;
                    lg9Var.h.a(i2, true);
                    int i7 = ((uf9) arrayList4.get(i2)).d;
                    int K0 = wh5Var.K0();
                    if ((wh5Var.m(i7) != null || Math.abs(i7 - K0) <= lg9Var.r * 9) && xwa.c()) {
                        of9 of9Var = new of9(lg9Var.getContext());
                        of9Var.a = ((uf9) arrayList4.get(i2)).d;
                        wh5Var.v0(of9Var);
                        break;
                    } else {
                        lg9Var.c.I0();
                        c97 c97Var = lg9Var.f;
                        c97Var.b = K0 < i7 ? 0 : 1;
                        c97Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                sk skVar = (sk) obj;
                EditTextBoldCursor editTextBoldCursor = skVar.l1;
                cn.x1(editTextBoldCursor);
                skVar.m1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                skVar.dismiss();
                break;
            case 24:
                ((kx9) obj).T.h4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                p9b p9bVar = ((q9b) obj).d2;
                int i9 = p9b.w;
                p9bVar.a(i2);
                break;
            case 27:
                ((p9b) obj).a(i2);
                break;
            default:
                mkb mkbVar = (mkb) obj;
                mkbVar.l0.E(i2);
                mkbVar.x0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}

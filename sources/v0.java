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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, xa7 xa7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = xa7Var;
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
                ((d8f) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((ni2) view).c(z, true);
                break;
            case 3:
                ((yv1) obj).w8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                v22 v22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                v22Var.j2.getActionBarMenuOnItemClick().b(i2);
                v22Var.k2.x(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                l64 l64Var = (l64) obj;
                if (l64Var.n != null && i2 != l64Var.s) {
                    d3f d3fVar = l64Var.r;
                    if (d3fVar != null) {
                        d3fVar.A = i2;
                    }
                    l64Var.b(i2, true);
                    l64Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((id4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                me4 me4Var = (me4) obj;
                ke4 ke4Var = me4Var.O;
                if (ke4Var != null && i2 < ke4Var.l.size()) {
                    ((ge4) me4Var.O.l.get(i2)).getClass();
                    ((ge4) me4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((nf5) obj).k1.x(i2, true);
                break;
            case 10:
                nf5 nf5Var = (nf5) ((ai5) obj).d;
                nf5Var.z0(i2);
                nf5Var.dismiss();
                break;
            case 11:
                dq6 dq6Var = (dq6) obj;
                if (!dq6Var.c.s() && !dq6Var.c.L) {
                    int v0 = dq6Var.v0(i2);
                    if (dq6Var.c.getCurrentPosition() == v0) {
                        Object k0 = dq6Var.k0();
                        if (k0 instanceof cq6) {
                            ((cq6) k0).y();
                            break;
                        }
                    } else {
                        dq6Var.C0(v0, true);
                        dq6Var.c.E(v0);
                        break;
                    }
                }
                break;
            case 12:
                ((zs6) obj).V.m1(i2 + 8);
                break;
            case 13:
                tib tibVar = (tib) obj;
                boolean contains = tibVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = tibVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    tibVar.e.remove(Integer.valueOf(i2));
                }
                nm.e0(tibVar.b, new gb7(tibVar, (byte) 3));
                break;
            case 14:
                ((st7) obj).E1(i2);
                break;
            case 15:
                s38 s38Var = (s38) obj;
                if (s38Var.e.getAdapter() instanceof o44) {
                    t54 t54Var = ((o44) s38Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !t54Var.A1) {
                        if (i2 == 0 && t54Var.z1) {
                            t54Var.O(true, true, false);
                            break;
                        }
                    } else {
                        t54Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                s38Var.e.x(i2, false);
                break;
            case 16:
                eg8 eg8Var = (eg8) obj;
                m8 m8Var = eg8Var.O;
                if (m8Var != null && m8Var.isShowing()) {
                    eg8Var.O.d(true);
                }
                if (i2 == 0) {
                    qk.J(eg8Var.getParentActivity(), eg8Var.L.a(), new ag8(eg8Var, (byte) 4));
                    break;
                } else {
                    eg8Var.i0(eg8Var.b, eg8Var.c, true, 0);
                    eg8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                sh8 sh8Var = (sh8) obj;
                m8 m8Var2 = sh8Var.q0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    sh8Var.q0.d(true);
                }
                if (i2 == 0) {
                    qk.J(sh8Var.getParentActivity(), sh8Var.Y.a(), new lh8(sh8Var, b2));
                    break;
                } else {
                    sh8Var.r0(0, true);
                    break;
                }
                break;
            case 18:
                xa7 xa7Var = (xa7) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    nm.h3(new xd7((Object) vfa.B(i2), xa7.E0(xa7Var.k), xa7Var.j1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((lw8) obj).b.x(i2, true);
                break;
            case 20:
                hhf hhfVar = (hhf) obj;
                if (hhfVar.b0 == null && view.getAlpha() != 0.0f) {
                    hhfVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    my8 my8Var = profileActivity.R;
                    if (!my8Var.r1) {
                        if (uqa.A0(my8Var.getClosestTab())) {
                            my8 my8Var2 = profileActivity.R;
                            profileActivity.R.b1(my8Var2.z1(my8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().r5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            xjb D = xjb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new dz8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new lt8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (uqa.A0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    my8 my8Var3 = profileActivity.R;
                    int z1 = my8Var3.z1(my8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(z1, a);
                    b81 b81Var = profileActivity.M5;
                    if (b81Var != null) {
                        b81Var.run();
                        profileActivity.M5 = null;
                    }
                    n41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<xa7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        xd7 xd7Var = new xd7((Object) profileActivity, a, z1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(z1, a, arrayList2);
                        u41.b0(profileActivity).K(R.raw.chats_archived, nm.X2(ki6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), ki6.M0(2131743334, null), xd7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    b81 b81Var2 = profileActivity.M5;
                    if (b81Var2 != null) {
                        b81Var2.run();
                        profileActivity.M5 = null;
                    }
                    n41.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<xa7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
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
                        profileActivity.R.m1(8);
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
                        profileActivity.M5 = new b81((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        mg7 mg7Var = new mg7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? u41.b0(profileActivity).L(R.raw.contact_check, ki6.G(i, "StorySavedTitle", new Object[0]), ki6.M0(2131743934, null), ki6.M0(2131743334, null), mg7Var).j() : u41.b0(profileActivity).J(R.raw.chats_archived, ki6.G(i, "StoryArchived", new Object[0]), ki6.M0(2131743334, null), 5000, false, mg7Var).j()).w = new fw8(profileActivity, zArr3, (byte) 12);
                        break;
                    }
                }
                break;
            case 22:
                g89 g89Var = ((r79) obj).h;
                nd5 nd5Var = g89Var.d;
                ArrayList arrayList4 = g89Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    g89Var.w = true;
                    g89Var.h.a(i2, true);
                    int i7 = ((p79) arrayList4.get(i2)).d;
                    int K0 = nd5Var.K0();
                    if ((nd5Var.m(i7) != null || Math.abs(i7 - K0) <= g89Var.r * 9) && fna.c()) {
                        j79 j79Var = new j79(g89Var.getContext());
                        j79Var.a = ((p79) arrayList4.get(i2)).d;
                        nd5Var.v0(j79Var);
                        break;
                    } else {
                        g89Var.c.I0();
                        m27 m27Var = g89Var.f;
                        m27Var.b = K0 < i7 ? 0 : 1;
                        m27Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                gk gkVar = (gk) obj;
                EditTextBoldCursor editTextBoldCursor = gkVar.l1;
                nm.x1(editTextBoldCursor);
                gkVar.m1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                gkVar.dismiss();
                break;
            case 24:
                ((xo9) obj).T.h4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                fza fzaVar = ((gza) obj).d2;
                int i9 = fza.w;
                fzaVar.a(i2);
                break;
            case 27:
                ((fza) obj).a(i2);
                break;
            default:
                z9b z9bVar = (z9b) obj;
                z9bVar.l0.E(i2);
                z9bVar.x0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}

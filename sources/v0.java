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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, fi7 fi7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = fi7Var;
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
                ((kyc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((jl2) view).c(z, true);
                break;
            case 3:
                ((yx1) obj).s8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                a52 a52Var = ((ChatAttachAlertPhotoLayout) obj).d;
                a52Var.j2.getActionBarMenuOnItemClick().b(i2);
                a52Var.k2.x(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                ha4 ha4Var = (ha4) obj;
                if (ha4Var.n != null && i2 != ha4Var.s) {
                    htc htcVar = ha4Var.r;
                    if (htcVar != null) {
                        htcVar.A = i2;
                    }
                    ha4Var.b(i2, true);
                    ha4Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ih4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                mi4 mi4Var = (mi4) obj;
                ki4 ki4Var = mi4Var.O;
                if (ki4Var != null && i2 < ki4Var.l.size()) {
                    ((gi4) mi4Var.O.l.get(i2)).getClass();
                    ((gi4) mi4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((vk5) obj).k1.x(i2, true);
                break;
            case 10:
                vk5 vk5Var = (vk5) ((tn5) obj).d;
                vk5Var.A0(i2);
                vk5Var.dismiss();
                break;
            case 11:
                sw6 sw6Var = (sw6) obj;
                if (!sw6Var.c.s() && !sw6Var.c.L) {
                    int u0 = sw6Var.u0(i2);
                    if (sw6Var.c.getCurrentPosition() == u0) {
                        Object j0 = sw6Var.j0();
                        if (j0 instanceof rw6) {
                            ((rw6) j0).y();
                            break;
                        }
                    } else {
                        sw6Var.C0(u0, true);
                        sw6Var.c.E(u0);
                        break;
                    }
                }
                break;
            case 12:
                ((f07) obj).V.l1(i2 + 8);
                break;
            case 13:
                oub oubVar = (oub) obj;
                boolean contains = oubVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = oubVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    oubVar.e.remove(Integer.valueOf(i2));
                }
                cn.e0(oubVar.b, new sj7(oubVar, b2));
                break;
            case 14:
                ((c18) obj).E1(i2);
                break;
            case 15:
                pb8 pb8Var = (pb8) obj;
                if (pb8Var.e.getAdapter() instanceof j84) {
                    p94 p94Var = ((j84) pb8Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !p94Var.A1) {
                        if (i2 == 0 && p94Var.z1) {
                            p94Var.O(true, true, false);
                            break;
                        }
                    } else {
                        p94Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                pb8Var.e.x(i2, false);
                break;
            case 16:
                ro8 ro8Var = (ro8) obj;
                o8 o8Var = ro8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    ro8Var.O.d(true);
                }
                if (i2 == 0) {
                    el.J(ro8Var.getParentActivity(), ro8Var.L.a(), new no8(ro8Var, (byte) 4));
                    break;
                } else {
                    ro8Var.h0(ro8Var.b, ro8Var.c, true, 0);
                    ro8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                gq8 gq8Var = (gq8) obj;
                o8 o8Var2 = gq8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    gq8Var.q0.d(true);
                }
                if (i2 == 0) {
                    el.J(gq8Var.getParentActivity(), gq8Var.Y.a(), new xp8(gq8Var, b2));
                    break;
                } else {
                    gq8Var.q0(0, true);
                    break;
                }
                break;
            case 18:
                fi7 fi7Var = (fi7) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    cn.g3(new ll7((Object) eqa.B(i2), fi7.E0(fi7Var.k), fi7Var.i1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((d59) obj).b.x(i2, true);
                break;
            case 20:
                l7d l7dVar = (l7d) obj;
                if (l7dVar.b0 == null && view.getAlpha() != 0.0f) {
                    l7dVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    f79 f79Var = profileActivity.R;
                    if (!f79Var.r1) {
                        if (a2b.z0(f79Var.getClosestTab())) {
                            f79 f79Var2 = profileActivity.R;
                            profileActivity.R.a1(f79Var2.y1(f79Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().p5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            svb D = svb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new n89(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new z19((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (a2b.z0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    f79 f79Var3 = profileActivity.R;
                    int y1 = f79Var3.y1(f79Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().R1().v(y1, a);
                    m91 m91Var = profileActivity.M5;
                    if (m91Var != null) {
                        m91Var.run();
                        profileActivity.M5 = null;
                    }
                    w51.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<fi7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        ll7 ll7Var = new ll7((Object) profileActivity, a, y1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().R1().e0(y1, a, arrayList2);
                        d61.b0(profileActivity).K(R.raw.chats_archived, cn.W2(xo6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), xo6.M0(2131743331, null), ll7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    m91 m91Var2 = profileActivity.M5;
                    if (m91Var2 != null) {
                        m91Var2.run();
                        profileActivity.M5 = null;
                    }
                    w51.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<fi7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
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
                        profileActivity.getMessagesController().R1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.M5 = new m91((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        sn7 sn7Var = new sn7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? d61.b0(profileActivity).L(R.raw.contact_check, xo6.G(i, "StorySavedTitle", new Object[0]), xo6.M0(2131743931, null), xo6.M0(2131743331, null), sn7Var).j() : d61.b0(profileActivity).J(R.raw.chats_archived, xo6.G(i, "StoryArchived", new Object[0]), xo6.M0(2131743331, null), 5000, false, sn7Var).j()).w = new l49(profileActivity, zArr3, (byte) 15);
                        break;
                    }
                }
                break;
            case 22:
                kh9 kh9Var = ((wg9) obj).h;
                ai5 ai5Var = kh9Var.d;
                ArrayList arrayList4 = kh9Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    kh9Var.w = true;
                    kh9Var.h.a(i2, true);
                    int i7 = ((ug9) arrayList4.get(i2)).d;
                    int K0 = ai5Var.K0();
                    if ((ai5Var.m(i7) != null || Math.abs(i7 - K0) <= kh9Var.r * 9) && yxa.c()) {
                        og9 og9Var = new og9(kh9Var.getContext());
                        og9Var.a = ((ug9) arrayList4.get(i2)).d;
                        ai5Var.v0(og9Var);
                        break;
                    } else {
                        kh9Var.c.I0();
                        r97 r97Var = kh9Var.f;
                        r97Var.b = K0 < i7 ? 0 : 1;
                        r97Var.d(i7, 0, false, false);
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
                ((ly9) obj).T.g4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                oab oabVar = ((pab) obj).d2;
                int i9 = oab.w;
                oabVar.a(i2);
                break;
            case 27:
                ((oab) obj).a(i2);
                break;
            default:
                llb llbVar = (llb) obj;
                llbVar.l0.E(i2);
                llbVar.x0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}

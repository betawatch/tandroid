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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, dc7 dc7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = dc7Var;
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
                ((ubf) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((oi2) view).c(z, true);
                break;
            case 3:
                ((yv1) obj).w8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                w22 w22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                w22Var.j2.getActionBarMenuOnItemClick().b(i2);
                w22Var.k2.x(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                m64 m64Var = (m64) obj;
                if (m64Var.n != null && i2 != m64Var.s) {
                    v6f v6fVar = m64Var.r;
                    if (v6fVar != null) {
                        v6fVar.A = i2;
                    }
                    m64Var.b(i2, true);
                    m64Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((jd4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ne4 ne4Var = (ne4) obj;
                le4 le4Var = ne4Var.O;
                if (le4Var != null && i2 < le4Var.l.size()) {
                    ((he4) ne4Var.O.l.get(i2)).getClass();
                    ((he4) ne4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((pf5) obj).k1.x(i2, true);
                break;
            case 10:
                pf5 pf5Var = (pf5) ((ci5) obj).d;
                pf5Var.z0(i2);
                pf5Var.dismiss();
                break;
            case 11:
                yq6 yq6Var = (yq6) obj;
                if (!yq6Var.c.s() && !yq6Var.c.L) {
                    int v0 = yq6Var.v0(i2);
                    if (yq6Var.c.getCurrentPosition() == v0) {
                        Object k0 = yq6Var.k0();
                        if (k0 instanceof xq6) {
                            ((xq6) k0).y();
                            break;
                        }
                    } else {
                        yq6Var.C0(v0, true);
                        yq6Var.c.E(v0);
                        break;
                    }
                }
                break;
            case 12:
                ((gu6) obj).V.m1(i2 + 8);
                break;
            case 13:
                okb okbVar = (okb) obj;
                boolean contains = okbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = okbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    okbVar.e.remove(Integer.valueOf(i2));
                }
                nm.e0(okbVar.b, new mc7(okbVar, (byte) 3));
                break;
            case 14:
                ((xu7) obj).E1(i2);
                break;
            case 15:
                l58 l58Var = (l58) obj;
                if (l58Var.e.getAdapter() instanceof p44) {
                    u54 u54Var = ((p44) l58Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !u54Var.A1) {
                        if (i2 == 0 && u54Var.z1) {
                            u54Var.O(true, true, false);
                            break;
                        }
                    } else {
                        u54Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                l58Var.e.x(i2, false);
                break;
            case 16:
                wh8 wh8Var = (wh8) obj;
                m8 m8Var = wh8Var.O;
                if (m8Var != null && m8Var.isShowing()) {
                    wh8Var.O.d(true);
                }
                if (i2 == 0) {
                    qk.J(wh8Var.getParentActivity(), wh8Var.L.a(), new sh8(wh8Var, (byte) 4));
                    break;
                } else {
                    wh8Var.i0(wh8Var.b, wh8Var.c, true, 0);
                    wh8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                kj8 kj8Var = (kj8) obj;
                m8 m8Var2 = kj8Var.q0;
                if (m8Var2 != null && m8Var2.isShowing()) {
                    kj8Var.q0.d(true);
                }
                if (i2 == 0) {
                    qk.J(kj8Var.getParentActivity(), kj8Var.Y.a(), new dj8(kj8Var, b2));
                    break;
                } else {
                    kj8Var.r0(0, true);
                    break;
                }
                break;
            case 18:
                dc7 dc7Var = (dc7) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    nm.h3(new ef7((Object) oha.B(i2), dc7.E0(dc7Var.k), dc7Var.j1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((cy8) obj).b.x(i2, true);
                break;
            case 20:
                flf flfVar = (flf) obj;
                if (flfVar.b0 == null && view.getAlpha() != 0.0f) {
                    flfVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    e09 e09Var = profileActivity.R;
                    if (!e09Var.r1) {
                        if (nsa.A0(e09Var.getClosestTab())) {
                            e09 e09Var2 = profileActivity.R;
                            profileActivity.R.b1(e09Var2.z1(e09Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().p5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            rlb D = rlb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new u09(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new dv8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (nsa.A0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    e09 e09Var3 = profileActivity.R;
                    int z1 = e09Var3.z1(e09Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(z1, a);
                    c81 c81Var = profileActivity.M5;
                    if (c81Var != null) {
                        c81Var.run();
                        profileActivity.M5 = null;
                    }
                    o41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<dc7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        ef7 ef7Var = new ef7((Object) profileActivity, a, z1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(z1, a, arrayList2);
                        v41.b0(profileActivity).K(R.raw.chats_archived, nm.X2(fj6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), fj6.M0(2131743300, null), ef7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    c81 c81Var2 = profileActivity.M5;
                    if (c81Var2 != null) {
                        c81Var2.run();
                        profileActivity.M5 = null;
                    }
                    o41.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<dc7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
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
                        profileActivity.M5 = new c81((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        sh7 sh7Var = new sh7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? v41.b0(profileActivity).L(R.raw.contact_check, fj6.G(i, "StorySavedTitle", new Object[0]), fj6.M0(2131743900, null), fj6.M0(2131743300, null), sh7Var).j() : v41.b0(profileActivity).J(R.raw.chats_archived, fj6.G(i, "StoryArchived", new Object[0]), fj6.M0(2131743300, null), 5000, false, sh7Var).j()).w = new zw8(profileActivity, zArr3, (byte) 17);
                        break;
                    }
                }
                break;
            case 22:
                z99 z99Var = ((l99) obj).h;
                pd5 pd5Var = z99Var.d;
                ArrayList arrayList4 = z99Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    z99Var.w = true;
                    z99Var.h.a(i2, true);
                    int i7 = ((j99) arrayList4.get(i2)).d;
                    int K0 = pd5Var.K0();
                    if ((pd5Var.m(i7) != null || Math.abs(i7 - K0) <= z99Var.r * 9) && apa.c()) {
                        d99 d99Var = new d99(z99Var.getContext());
                        d99Var.a = ((j99) arrayList4.get(i2)).d;
                        pd5Var.v0(d99Var);
                        break;
                    } else {
                        z99Var.c.I0();
                        t37 t37Var = z99Var.f;
                        t37Var.b = K0 < i7 ? 0 : 1;
                        t37Var.d(i7, 0, false, false);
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
                ((qq9) obj).T.h4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                z0b z0bVar = ((a1b) obj).d2;
                int i9 = z0b.w;
                z0bVar.a(i2);
                break;
            case 27:
                ((z0b) obj).a(i2);
                break;
            default:
                sbb sbbVar = (sbb) obj;
                sbbVar.l0.E(i2);
                sbbVar.x0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}

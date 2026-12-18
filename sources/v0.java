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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, ug7 ug7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = ug7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 9;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((yvc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((gk2) view).c(z, true);
                break;
            case 3:
                ((zw1) obj).p8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var = ((ChatAttachAlertPhotoLayout) obj).d;
                d42Var.j2.getActionBarMenuOnItemClick().b(i2);
                d42Var.k2.v(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                a94 a94Var = (a94) obj;
                if (a94Var.n != null && i2 != a94Var.s) {
                    zqc zqcVar = a94Var.r;
                    if (zqcVar != null) {
                        zqcVar.A = i2;
                    }
                    a94Var.b(i2, true);
                    a94Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((eg4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ih4 ih4Var = (ih4) obj;
                gh4 gh4Var = ih4Var.O;
                if (gh4Var != null && i2 < gh4Var.l.size()) {
                    ((ch4) ih4Var.O.l.get(i2)).getClass();
                    ((ch4) ih4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((nj5) obj).k1.x(i2, true);
                break;
            case 10:
                nj5 nj5Var = (nj5) ((mm5) obj).d;
                nj5Var.y0(i2);
                nj5Var.dismiss();
                break;
            case 11:
                iv6 iv6Var = (iv6) obj;
                if (!iv6Var.c.s() && !iv6Var.c.L) {
                    int u0 = iv6Var.u0(i2);
                    if (iv6Var.c.getCurrentPosition() == u0) {
                        Object j0 = iv6Var.j0();
                        if (j0 instanceof hv6) {
                            ((hv6) j0).x();
                            break;
                        }
                    } else {
                        iv6Var.C0(u0, true);
                        iv6Var.c.E(u0);
                        break;
                    }
                }
                break;
            case 12:
                ((uy6) obj).V.k1(i2 + 8);
                break;
            case 13:
                nsb nsbVar = (nsb) obj;
                boolean contains = nsbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = nsbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    nsbVar.e.remove(Integer.valueOf(i2));
                }
                cm.e0(nsbVar.b, new hi7(nsbVar, b2));
                break;
            case 14:
                ((pz7) obj).G1(i2);
                break;
            case 15:
                aa8 aa8Var = (aa8) obj;
                if (aa8Var.e.getAdapter() instanceof c74) {
                    i84 i84Var = ((c74) aa8Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !i84Var.A1) {
                        if (i2 == 0 && i84Var.z1) {
                            i84Var.O(true, true, false);
                            break;
                        }
                    } else {
                        i84Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                aa8Var.e.x(i2, false);
                break;
            case 16:
                fn8 fn8Var = (fn8) obj;
                o8 o8Var = fn8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    fn8Var.O.d(true);
                }
                if (i2 == 0) {
                    ek.J(fn8Var.getParentActivity(), fn8Var.L.a(), new bn8(fn8Var, (byte) 4));
                    break;
                } else {
                    fn8Var.h0(fn8Var.b, fn8Var.c, true, 0);
                    fn8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                so8 so8Var = (so8) obj;
                o8 o8Var2 = so8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    so8Var.q0.d(true);
                }
                if (i2 == 0) {
                    ek.J(so8Var.getParentActivity(), so8Var.Y.a(), new lo8(so8Var, b2));
                    break;
                } else {
                    so8Var.q0(0, true);
                    break;
                }
                break;
            case 18:
                ug7 ug7Var = (ug7) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    cm.f3(new zj7((Object) noa.B(i2), ug7.B0(ug7Var.k), ug7Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((q39) obj).b.x(i2, true);
                break;
            case 20:
                c5d c5dVar = (c5d) obj;
                if (c5dVar.b0 == null && view.getAlpha() != 0.0f) {
                    c5dVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.v7;
                if (i2 == 0) {
                    s59 s59Var = profileActivity.R;
                    if (!s59Var.p1) {
                        if (m0b.y0(s59Var.getClosestTab())) {
                            s59 s59Var2 = profileActivity.R;
                            profileActivity.R.Z0(s59Var2.x1(s59Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            qtb D = qtb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new r59(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new m09((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (m0b.y0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    s59 s59Var3 = profileActivity.R;
                    int x1 = s59Var3.x1(s59Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    m81 m81Var = profileActivity.G5;
                    if (m81Var != null) {
                        m81Var.run();
                        profileActivity.G5 = null;
                    }
                    w41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<ug7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        zj7 zj7Var = new zj7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        d51.b0(profileActivity).K(R.raw.chats_archived, cm.V2(on6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), on6.M0(2131743407, null), zj7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    m81 m81Var2 = profileActivity.G5;
                    if (m81Var2 != null) {
                        m81Var2.run();
                        profileActivity.G5 = null;
                    }
                    w41.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<ug7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        int i5 = 0;
                        for (int i6 = 0; i6 < actionModeSelected2.size(); i6++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i6).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i5++;
                            }
                        }
                        i = i5;
                    } else {
                        i = 0;
                    }
                    profileActivity.R.E(false);
                    if (z3) {
                        profileActivity.R.k1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i7);
                            zArr2[i7] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.G5 = new m81((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        lm7 lm7Var = new lm7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? d51.b0(profileActivity).L(R.raw.contact_check, on6.G(i, "StorySavedTitle", new Object[0]), on6.M0(2131744005, null), on6.M0(2131743407, null), lm7Var).j() : d51.b0(profileActivity).J(R.raw.chats_archived, on6.G(i, "StoryArchived", new Object[0]), on6.M0(2131743407, null), 5000, false, lm7Var).j()).w = new k39(profileActivity, zArr3, b3);
                        break;
                    }
                }
                break;
            case 22:
                rf9 rf9Var = ((cf9) obj).h;
                tg5 tg5Var = rf9Var.d;
                ArrayList arrayList4 = rf9Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    rf9Var.w = true;
                    rf9Var.h.a(i2, true);
                    int i8 = ((af9) arrayList4.get(i2)).d;
                    int K0 = tg5Var.K0();
                    if ((tg5Var.m(i8) != null || Math.abs(i8 - K0) <= rf9Var.r * 9) && hwa.c()) {
                        ue9 ue9Var = new ue9(rf9Var.getContext());
                        ue9Var.a = ((af9) arrayList4.get(i2)).d;
                        tg5Var.v0(ue9Var);
                        break;
                    } else {
                        rf9Var.c.I0();
                        f87 f87Var = rf9Var.f;
                        f87Var.b = K0 < i8 ? 0 : 1;
                        f87Var.d(i8, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                sj sjVar = (sj) obj;
                EditTextBoldCursor editTextBoldCursor = sjVar.l1;
                cm.w1(editTextBoldCursor);
                sjVar.m1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                sjVar.dismiss();
                break;
            case 24:
                ((tw9) obj).T.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i9 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                s8b s8bVar = ((t8b) obj).d2;
                int i10 = s8b.w;
                s8bVar.a(i2);
                break;
            case 27:
                ((s8b) obj).a(i2);
                break;
            default:
                njb njbVar = (njb) obj;
                njbVar.l0.E(i2);
                njbVar.w0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}

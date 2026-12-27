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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, vh7 vh7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = vh7Var;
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
                ((qhe) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((l) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((al2) view).c(z, true);
                break;
            case 3:
                ((rx1) obj).w8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var = ((ChatAttachAlertPhotoLayout) obj).d;
                t42Var.j2.getActionBarMenuOnItemClick().b(i2);
                t42Var.k2.x(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                ba4 ba4Var = (ba4) obj;
                if (ba4Var.n != null && i2 != ba4Var.s) {
                    lce lceVar = ba4Var.r;
                    if (lceVar != null) {
                        lceVar.A = i2;
                    }
                    ba4Var.b(i2, true);
                    ba4Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((bh4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                fi4 fi4Var = (fi4) obj;
                di4 di4Var = fi4Var.O;
                if (di4Var != null && i2 < di4Var.l.size()) {
                    ((zh4) fi4Var.O.l.get(i2)).getClass();
                    ((zh4) fi4Var.O.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((mk5) obj).k1.x(i2, true);
                break;
            case 10:
                mk5 mk5Var = (mk5) ((kn5) obj).d;
                mk5Var.A0(i2);
                mk5Var.dismiss();
                break;
            case 11:
                lw6 lw6Var = (lw6) obj;
                if (!lw6Var.c.r() && !lw6Var.c.L) {
                    int v0 = lw6Var.v0(i2);
                    if (lw6Var.c.getCurrentPosition() == v0) {
                        Object k0 = lw6Var.k0();
                        if (k0 instanceof kw6) {
                            ((kw6) k0).x();
                            break;
                        }
                    } else {
                        lw6Var.C0(v0, true);
                        lw6Var.c.E(v0);
                        break;
                    }
                }
                break;
            case 12:
                ((xz6) obj).V.l1(i2 + 8);
                break;
            case 13:
                hub hubVar = (hub) obj;
                boolean contains = hubVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = hubVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    hubVar.e.remove(Integer.valueOf(i2));
                }
                an.e0(hubVar.b, new gi7(hubVar, (byte) 3));
                break;
            case 14:
                ((y08) obj).E1(i2);
                break;
            case 15:
                lb8 lb8Var = (lb8) obj;
                if (lb8Var.e.getAdapter() instanceof d84) {
                    j94 j94Var = ((d84) lb8Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !j94Var.A1) {
                        if (i2 == 0 && j94Var.z1) {
                            j94Var.N(true, true, false);
                            break;
                        }
                    } else {
                        j94Var.N(true, false, i2 == 1);
                        break;
                    }
                }
                lb8Var.e.x(i2, false);
                break;
            case 16:
                no8 no8Var = (no8) obj;
                o8 o8Var = no8Var.O;
                if (o8Var != null && o8Var.isShowing()) {
                    no8Var.O.d(true);
                }
                if (i2 == 0) {
                    dl.J(no8Var.getParentActivity(), no8Var.L.a(), new jo8(no8Var, (byte) 4));
                    break;
                } else {
                    no8Var.i0(no8Var.b, no8Var.c, true, 0);
                    no8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                bq8 bq8Var = (bq8) obj;
                o8 o8Var2 = bq8Var.q0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    bq8Var.q0.d(true);
                }
                if (i2 == 0) {
                    dl.J(bq8Var.getParentActivity(), bq8Var.Y.a(), new tp8(bq8Var, b2));
                    break;
                } else {
                    bq8Var.r0(0, true);
                    break;
                }
                break;
            case 18:
                vh7 vh7Var = (vh7) obj;
                int i3 = PopupNotificationActivity.f0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    an.h3(new zk7((Object) wpa.B(i2), vh7.E0(vh7Var.k), vh7Var.i1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((y49) obj).b.x(i2, true);
                break;
            case 20:
                sqe sqeVar = (sqe) obj;
                if (sqeVar.b0 == null && view.getAlpha() != 0.0f) {
                    sqeVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i2 == 0) {
                    a79 a79Var = profileActivity.R;
                    if (!a79Var.r1) {
                        if (s1b.z0(a79Var.getClosestTab())) {
                            a79 a79Var2 = profileActivity.R;
                            profileActivity.R.a1(a79Var2.y1(a79Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().r5()) {
                            profileActivity.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                            lvb D = lvb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new l89(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new w19((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (s1b.z0(profileActivity.R.getClosestTab())) {
                    long a = profileActivity.a();
                    a79 a79Var3 = profileActivity.R;
                    int y1 = a79Var3.y1(a79Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().S1().v(y1, a);
                    g91 g91Var = profileActivity.M5;
                    if (g91Var != null) {
                        g91Var.run();
                        profileActivity.M5 = null;
                    }
                    q51.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<vh7> actionModeSelected = profileActivity.R.getActionModeSelected();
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
                        zk7 zk7Var = new zk7((Object) profileActivity, a, y1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().S1().e0(y1, a, arrayList2);
                        x51.b0(profileActivity).K(R.raw.chats_archived, an.X2(qo6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), qo6.M0(2131743334, null), zk7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    g91 g91Var2 = profileActivity.M5;
                    if (g91Var2 != null) {
                        g91Var2.run();
                        profileActivity.M5 = null;
                    }
                    q51.e();
                    boolean z3 = profileActivity.R.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<vh7> actionModeSelected2 = profileActivity.R.getActionModeSelected();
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
                        profileActivity.M5 = new g91((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        un7 un7Var = new un7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? x51.b0(profileActivity).L(R.raw.contact_check, qo6.G(i, "StorySavedTitle", new Object[0]), qo6.M0(2131743934, null), qo6.M0(2131743334, null), un7Var).j() : x51.b0(profileActivity).J(R.raw.chats_archived, qo6.G(i, "StoryArchived", new Object[0]), qo6.M0(2131743334, null), 5000, false, un7Var).j()).w = new g49(profileActivity, zArr3, (byte) 15);
                        break;
                    }
                }
                break;
            case 22:
                fh9 fh9Var = ((rg9) obj).h;
                rh5 rh5Var = fh9Var.d;
                ArrayList arrayList4 = fh9Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    fh9Var.w = true;
                    fh9Var.h.a(i2, true);
                    int i7 = ((pg9) arrayList4.get(i2)).d;
                    int K0 = rh5Var.K0();
                    if ((rh5Var.m(i7) != null || Math.abs(i7 - K0) <= fh9Var.r * 9) && pxa.c()) {
                        jg9 jg9Var = new jg9(fh9Var.getContext());
                        jg9Var.a = ((pg9) arrayList4.get(i2)).d;
                        rh5Var.v0(jg9Var);
                        break;
                    } else {
                        fh9Var.c.I0();
                        j97 j97Var = fh9Var.f;
                        j97Var.b = K0 < i7 ? 0 : 1;
                        j97Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                rk rkVar = (rk) obj;
                EditTextBoldCursor editTextBoldCursor = rkVar.l1;
                an.x1(editTextBoldCursor);
                rkVar.m1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                rkVar.dismiss();
                break;
            case 24:
                ((ey9) obj).T.h4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.t0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                hab habVar = ((iab) obj).d2;
                int i9 = hab.w;
                habVar.a(i2);
                break;
            case 27:
                ((hab) obj).a(i2);
                break;
            default:
                elb elbVar = (elb) obj;
                elbVar.l0.E(i2);
                elbVar.x0(i2, true);
                break;
        }
    }

    public /* synthetic */ v0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}

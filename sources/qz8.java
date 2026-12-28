// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qz8 extends c6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ProfileActivity b;

    public qz8(ProfileActivity profileActivity, Context context) {
        this.b = profileActivity;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.String, re] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // c6
    public final void b(int i) {
        long j;
        int i2;
        ?? r6;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        zoa zoaVar;
        ProfileActivity profileActivity = this.b;
        if (profileActivity.getParentActivity() != null) {
            if (i == -1) {
                my8 my8Var = profileActivity.R;
                if (my8Var == null || (zoaVar = my8Var.z0) == null || !zoaVar.s0) {
                    profileActivity.finishFragment();
                    return;
                } else {
                    profileActivity.c4();
                    return;
                }
            }
            final byte b = 2;
            if (i == 2) {
                profileActivity.n3(false);
                return;
            }
            final byte b2 = 1;
            if (i == 1) {
                qzc b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", b22.id);
                bundle.putBoolean("addContact", true);
                bw2 bw2Var = new bw2(bundle, profileActivity.D0);
                bw2Var.S = new hy8(profileActivity, b22);
                profileActivity.presentFragment(bw2Var);
                return;
            }
            if (i == 3) {
                Bundle k = rh4.k(3, "onlySelect", "dialogsType", true);
                k.putString("selectAlertString", ki6.M0(2131745186, null));
                k.putString("selectAlertStringGroup", ki6.M0(2131745187, null));
                zm3 zm3Var = new zm3(k);
                zm3Var.H2 = profileActivity;
                profileActivity.presentFragment(zm3Var);
                return;
            }
            if (i == 4) {
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", profileActivity.h1);
                profileActivity.presentFragment(new bw2(bundle2, profileActivity.D0));
                return;
            }
            byte b3 = 18;
            if (i == 5) {
                qzc b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b23 == null || profileActivity.getParentActivity() == null) {
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                String M0 = ki6.M0(2131751475, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131754056, null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new ed8(this, b23, b3));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                profileActivity.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, profileActivity.D0);
                    return;
                }
                return;
            }
            if (i == 7) {
                profileActivity.h3(false);
                return;
            }
            if (i == 45) {
                profileActivity.h3(true);
                return;
            }
            if (i == 46) {
                if (!profileActivity.getUserConfig().p()) {
                    Activity parentActivity = profileActivity.getParentActivity();
                    i11 = ((e) profileActivity).currentAccount;
                    new lt8(profileActivity, parentActivity, i11, false, 41, false, null).show();
                    return;
                }
                wie wieVar = profileActivity.D0;
                qy8 qy8Var = new qy8(this, b);
                Pattern pattern = qk.a;
                Context context = this.a;
                if (context != null) {
                    boolean[] zArr = new boolean[1];
                    dz0 h = g59.h(1, null, context, false);
                    qy0 qy0Var = h.z0;
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    linearLayout.setClipChildren(false);
                    linearLayout.setClipToPadding(false);
                    sa9 sa9Var = new sa9(context);
                    linearLayout.addView(sa9Var, nqh.t(yv7.u1, yv7.u1, 17, 0, 21, 0, 11));
                    sa9Var.f(R.raw.raised_hand, yv7.u1, yv7.u1, null);
                    sa9Var.setAutoRepeat(false);
                    sa9Var.d();
                    TextView textView2 = new TextView(context);
                    textView2.setTypeface(nm.o());
                    textView2.setGravity(17);
                    textView2.setText(ki6.M0(2131751345, null));
                    textView2.setTextSize(1, 20.0f);
                    int i12 = aje.A6;
                    cke.X(textView2, i12, wieVar);
                    linearLayout.addView(textView2, nqh.t(-1, -2, 17, 20, 0, 20, 14));
                    mt8 mt8Var = new mt8(context, wieVar);
                    mt8Var.a.l(ki6.M0(2131751344, null), false);
                    mt8Var.b.setText(ki6.M0(2131751341, null));
                    mt8Var.d.setVisibility(8);
                    ImageView imageView = mt8Var.c;
                    imageView.setImageResource(R.drawable.menu_photo_off_24);
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                    cke.s(imageView, i12, wieVar, mode);
                    linearLayout.addView(mt8Var, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    mt8 mt8Var2 = new mt8(context, wieVar);
                    mt8Var2.a.l(ki6.M0(2131751343, null), false);
                    mt8Var2.b.setText(ki6.M0(2131751340, null));
                    mt8Var2.d.setVisibility(8);
                    ImageView imageView2 = mt8Var2.c;
                    imageView2.setImageResource(R.drawable.menu_share_off_24);
                    cke.s(imageView2, i12, wieVar, mode);
                    linearLayout.addView(mt8Var2, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                    mt8 mt8Var3 = new mt8(context, wieVar);
                    mt8Var3.a.l(ki6.M0(2131751342, null), false);
                    mt8Var3.b.setText(ki6.M0(2131751339, null));
                    mt8Var3.d.setVisibility(8);
                    ImageView imageView3 = mt8Var3.c;
                    imageView3.setImageResource(R.drawable.menu_download_off_24);
                    cke.s(imageView3, i12, wieVar, mode);
                    linearLayout.addView(mt8Var3, nqh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
                    v61 v61Var = new v61(wieVar, context, true);
                    v61Var.setOnClickListener(new s(zArr, qy0Var, (byte) 16));
                    v61Var.f();
                    v61Var.i(ki6.M0(2131751346, null), false, true);
                    linearLayout.addView(v61Var, nqh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
                    h.Q = linearLayout;
                    h.show();
                    h.m(new og2(zArr, qy8Var, (byte) 25));
                    return;
                }
                return;
            }
            if (i == 47) {
                profileActivity.getMessagesController().y5(profileActivity.h1, 0, false, new lq2(profileActivity, r9, b2));
                return;
            }
            final byte b4 = 0;
            if (i == 23) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(profileActivity.getParentActivity());
                String J0 = ki6.J0(1, "DeleteTopics");
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = J0;
                i10 = ((e) profileActivity).currentAccount;
                TLRPC.TL_forumTopic g = gj7.w1(i10).m4.g(profileActivity.i1, profileActivity.j1);
                zeVar2.X = ki6.a0("DeleteSelectedTopic", null, 2131751421, g == null ? "topic" : g.title);
                alertDialog$Builder2.j(ki6.M0(2131751521, null), new re(this) { // from class: oz8
                    public final /* synthetic */ qz8 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                    @Override // re
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void u(ze zeVar3, int i13) {
                        jr5 jr5Var;
                        jr5 jr5Var2;
                        jr5 jr5Var3;
                        jr5 jr5Var4;
                        int i14;
                        int i15;
                        boolean z;
                        qi7 qi7Var;
                        TLRPC.Photo photo;
                        byte b5 = b4;
                        qz8 qz8Var = this.b;
                        switch (b5) {
                            case 0:
                                ArrayList arrayList = new ArrayList();
                                ProfileActivity profileActivity2 = qz8Var.b;
                                arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                profileActivity2.M1 = (byte) 0;
                                jr5Var = ((e) profileActivity2).parentLayout;
                                if (jr5Var != null) {
                                    jr5Var2 = ((e) profileActivity2).parentLayout;
                                    if (jr5Var2.getFragmentStack() != null) {
                                        for (int i16 = 0; i16 < jr5Var3.getFragmentStack().size(); i16++) {
                                            jr5Var4 = ((e) profileActivity2).parentLayout;
                                            e eVar = (e) jr5Var4.getFragmentStack().get(i16);
                                            if ((eVar instanceof yv1) && ((yv1) eVar).b() == profileActivity2.j1) {
                                                eVar.removeSelfFromStack();
                                            }
                                        }
                                    }
                                }
                                profileActivity2.finishFragment();
                                Activity parentActivity2 = profileActivity2.getParentActivity();
                                if (parentActivity2 != null) {
                                    new u41(h31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, ki6.J0(1, "TopicsDeleted")).j();
                                }
                                zeVar3.dismiss();
                                break;
                            case 1:
                                ProfileActivity profileActivity3 = qz8Var.b;
                                i14 = ((e) profileActivity3).currentAccount;
                                if (gj7.w1(i14).B2()) {
                                    i15 = ((e) profileActivity3).currentAccount;
                                    jog.b(i15);
                                    break;
                                } else {
                                    profileActivity3.m1 = true;
                                    profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                    break;
                                }
                            default:
                                ProfileActivity profileActivity4 = qz8Var.b;
                                int realPosition = profileActivity4.r0.getRealPosition();
                                TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                rzc rzcVar = profileActivity4.z2;
                                if (profileActivity4.M2 == null || realPosition != 0) {
                                    if (profileActivity4.E5 && F != null && rzcVar != null && (photo = rzcVar.fallback_photo) != null && photo.id == F.id) {
                                        rzcVar.fallback_photo = null;
                                        rzcVar.flags &= -4194305;
                                        profileActivity4.getMessagesStorage().q2(rzcVar, true);
                                        profileActivity4.B4(false);
                                    }
                                    if (profileActivity4.r0.getRealCount() == 1) {
                                        profileActivity4.Q3(true);
                                    }
                                    if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                        TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                        if (F2 != null) {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                            TLRPC.PhotoSize y = og4.y(F2.sizes, 90, false, null, false);
                                            TLRPC.PhotoSize y2 = og4.y(F2.sizes, 1000, false, null, false);
                                            if (y != null && y2 != null) {
                                                profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                            }
                                        } else {
                                            profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                        }
                                        profileActivity4.getMessagesController().k0(null);
                                    } else {
                                        f6c f6cVar = new f6c((byte) 0);
                                        f6cVar.id = F.id;
                                        f6cVar.access_hash = F.access_hash;
                                        byte[] bArr = F.file_reference;
                                        f6cVar.file_reference = bArr;
                                        if (bArr == null) {
                                            f6cVar.file_reference = new byte[0];
                                        }
                                        profileActivity4.getMessagesController().k0(f6cVar);
                                        xl7 messagesStorage = profileActivity4.getMessagesStorage();
                                        messagesStorage.a.b(new xj7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                    }
                                    ye5 ye5Var = profileActivity4.r0;
                                    ArrayList arrayList2 = ye5Var.b1;
                                    ArrayList arrayList3 = ye5Var.Z0;
                                    if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                        z = false;
                                    } else {
                                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                        if (photo2 == null || (qi7Var = ye5Var.W0) == null) {
                                            arrayList3.remove(realPosition);
                                            ye5Var.Y0.remove(realPosition);
                                            ye5Var.X0.remove(realPosition);
                                            ye5Var.a1.remove(realPosition);
                                            arrayList2.remove(realPosition);
                                            ye5Var.c1.remove(realPosition);
                                            ye5Var.d1.remove(realPosition);
                                            ye5Var.e1.remove(realPosition);
                                            ye5Var.h1.delete(realPosition);
                                            ye5Var.f1.remove(realPosition);
                                            if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                ye5Var.T0 = (yt5) arrayList2.get(0);
                                                ye5Var.U0 = null;
                                                ye5Var.V0 = null;
                                            }
                                            ye5Var.H0.g();
                                            z = arrayList3.isEmpty();
                                        } else {
                                            qi7Var.e(photo2.id);
                                            z = true;
                                        }
                                    }
                                    if (z || profileActivity4.r0.getRealCount() <= 0) {
                                        profileActivity4.r0.setVisibility(8);
                                        profileActivity4.i0.setForegroundAlpha(1.0f);
                                        profileActivity4.b0.setVisibility(0);
                                        profileActivity4.L0 = true;
                                        View m = profileActivity4.c.m(0);
                                        if (m != null) {
                                            profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), h63.h);
                                            break;
                                        }
                                    }
                                } else {
                                    profileActivity4.u0.a();
                                    if (profileActivity4.D6 != 0) {
                                        profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                    }
                                    profileActivity4.s2 = (nm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || nm.E1()) ? false : true;
                                    profileActivity4.M2 = null;
                                    profileActivity4.N2 = null;
                                    ye5 ye5Var2 = profileActivity4.r0;
                                    ye5Var2.L0 = true;
                                    ye5Var2.O0 = profileActivity4.O2;
                                    ye5Var2.u1 = null;
                                    ye5Var2.v1 = null;
                                    ye5Var2.setCreateThumbFromParent(false);
                                    profileActivity4.B4(true);
                                    profileActivity4.Z3(false, true);
                                    yv7 notificationCenter = profileActivity4.getNotificationCenter();
                                    int i17 = gj7.A5;
                                    notificationCenter.k(2, Integer.valueOf(gj7.A5));
                                    profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                    profileActivity4.getUserConfig().u(true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                alertDialog$Builder2.g(ki6.M0(2131752532, null), new q78((byte) 16));
                zeVar2.show();
                TextView textView3 = (TextView) zeVar2.d(-1);
                if (textView3 != null) {
                    cke.X(textView3, aje.k7, null);
                    return;
                }
                return;
            }
            if (i == 24) {
                uj9.B0(profileActivity.a(), profileActivity);
                return;
            }
            if (i == 12) {
                if (profileActivity.t1) {
                    profileActivity.presentFragment(zse.n0(profileActivity.i1, profileActivity.j1));
                    return;
                }
                Bundle bundle3 = new Bundle();
                long j2 = profileActivity.i1;
                if (j2 != 0) {
                    bundle3.putLong("chat_id", j2);
                } else if (profileActivity.v2) {
                    bundle3.putLong("user_id", profileActivity.h1);
                }
                ab2 ab2Var = new ab2(bundle3);
                vub vubVar = profileActivity.y2;
                if (vubVar != null) {
                    ab2Var.y0(vubVar);
                } else {
                    ab2Var.z0(profileActivity.z2);
                }
                profileActivity.presentFragment(ab2Var);
                return;
            }
            if (i == 41) {
                profileActivity.presentFragment(new UserInfoActivity());
                return;
            }
            if (i == 9) {
                qzc b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                if (b24 != null) {
                    Bundle k2 = rh4.k(2, "onlySelect", "dialogsType", true);
                    k2.putBoolean("resetDelegate", false);
                    k2.putBoolean("closeFragment", false);
                    zm3 zm3Var2 = new zm3(k2);
                    zm3Var2.H2 = new bd8((Object) this, (Object) b24, (Object) zm3Var2, (byte) 3);
                    profileActivity.presentFragment(zm3Var2);
                    return;
                }
                return;
            }
            if (i == 10) {
                profileActivity.s3();
                return;
            }
            if (i == 14) {
                try {
                    if (profileActivity.H2 != null) {
                        j = fj3.E(r0.id);
                    } else {
                        j = profileActivity.h1;
                        if (j == 0) {
                            long j3 = profileActivity.i1;
                            if (j3 == 0) {
                                return;
                            } else {
                                j = -j3;
                            }
                        }
                    }
                    sy6 mediaDataController = profileActivity.getMediaDataController();
                    Pattern pattern2 = sy6.X1;
                    mediaDataController.A0(j, 0, null);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            }
            if (i == 15) {
                i2 = 16;
            } else {
                if (i != 16) {
                    if (i == 17) {
                        Bundle bundle4 = new Bundle();
                        bundle4.putLong("chat_id", profileActivity.i1);
                        bundle4.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle4.putBoolean("open_search", true);
                        uh2 uh2Var = new uh2(bundle4);
                        uh2Var.J0(profileActivity.y2);
                        profileActivity.presentFragment(uh2Var);
                        return;
                    }
                    if (i == 18) {
                        profileActivity.v3();
                        return;
                    }
                    if (i == 19) {
                        profileActivity.presentFragment(z9b.m0(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1)), false));
                        return;
                    }
                    if (i == 22) {
                        profileActivity.z3();
                        return;
                    }
                    if (i == 38) {
                        profileActivity.p3();
                        return;
                    }
                    if (i == 48) {
                        nrf nrfVar = new nrf(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)));
                        nrfVar.j0 = true;
                        profileActivity.presentFragment(nrfVar);
                        return;
                    }
                    if (i == 39) {
                        Bundle i13 = g59.i(2, TeXSymbolParser.TYPE_ATTR);
                        i13.putLong("dialog_id", -profileActivity.i1);
                        zs6 zs6Var = new zs6(i13, null);
                        zs6Var.c = profileActivity.y2;
                        profileActivity.presentFragment(zs6Var);
                        return;
                    }
                    if (i == 20) {
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        String M02 = ki6.M0(2131754031, null);
                        ze zeVar3 = alertDialog$Builder3.a;
                        zeVar3.V = M02;
                        zeVar3.X = ki6.M0(2131754032, null);
                        alertDialog$Builder3.j(ki6.M0(2131744368, null), new re(this) { // from class: oz8
                            public final /* synthetic */ qz8 b;

                            {
                                this.b = this;
                            }

                            /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                            @Override // re
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void u(ze zeVar32, int i132) {
                                jr5 jr5Var;
                                jr5 jr5Var2;
                                jr5 jr5Var3;
                                jr5 jr5Var4;
                                int i14;
                                int i15;
                                boolean z;
                                qi7 qi7Var;
                                TLRPC.Photo photo;
                                byte b5 = b2;
                                qz8 qz8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ArrayList arrayList = new ArrayList();
                                        ProfileActivity profileActivity2 = qz8Var.b;
                                        arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                        profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                        profileActivity2.M1 = (byte) 0;
                                        jr5Var = ((e) profileActivity2).parentLayout;
                                        if (jr5Var != null) {
                                            jr5Var2 = ((e) profileActivity2).parentLayout;
                                            if (jr5Var2.getFragmentStack() != null) {
                                                for (int i16 = 0; i16 < jr5Var3.getFragmentStack().size(); i16++) {
                                                    jr5Var4 = ((e) profileActivity2).parentLayout;
                                                    e eVar = (e) jr5Var4.getFragmentStack().get(i16);
                                                    if ((eVar instanceof yv1) && ((yv1) eVar).b() == profileActivity2.j1) {
                                                        eVar.removeSelfFromStack();
                                                    }
                                                }
                                            }
                                        }
                                        profileActivity2.finishFragment();
                                        Activity parentActivity2 = profileActivity2.getParentActivity();
                                        if (parentActivity2 != null) {
                                            new u41(h31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, ki6.J0(1, "TopicsDeleted")).j();
                                        }
                                        zeVar32.dismiss();
                                        break;
                                    case 1:
                                        ProfileActivity profileActivity3 = qz8Var.b;
                                        i14 = ((e) profileActivity3).currentAccount;
                                        if (gj7.w1(i14).B2()) {
                                            i15 = ((e) profileActivity3).currentAccount;
                                            jog.b(i15);
                                            break;
                                        } else {
                                            profileActivity3.m1 = true;
                                            profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                            break;
                                        }
                                    default:
                                        ProfileActivity profileActivity4 = qz8Var.b;
                                        int realPosition = profileActivity4.r0.getRealPosition();
                                        TLRPC.Photo F = profileActivity4.r0.F(realPosition);
                                        rzc rzcVar = profileActivity4.z2;
                                        if (profileActivity4.M2 == null || realPosition != 0) {
                                            if (profileActivity4.E5 && F != null && rzcVar != null && (photo = rzcVar.fallback_photo) != null && photo.id == F.id) {
                                                rzcVar.fallback_photo = null;
                                                rzcVar.flags &= -4194305;
                                                profileActivity4.getMessagesStorage().q2(rzcVar, true);
                                                profileActivity4.B4(false);
                                            }
                                            if (profileActivity4.r0.getRealCount() == 1) {
                                                profileActivity4.Q3(true);
                                            }
                                            if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                if (F2 != null) {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                    TLRPC.PhotoSize y = og4.y(F2.sizes, 90, false, null, false);
                                                    TLRPC.PhotoSize y2 = og4.y(F2.sizes, 1000, false, null, false);
                                                    if (y != null && y2 != null) {
                                                        profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                        profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                    }
                                                } else {
                                                    profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                }
                                                profileActivity4.getMessagesController().k0(null);
                                            } else {
                                                f6c f6cVar = new f6c((byte) 0);
                                                f6cVar.id = F.id;
                                                f6cVar.access_hash = F.access_hash;
                                                byte[] bArr = F.file_reference;
                                                f6cVar.file_reference = bArr;
                                                if (bArr == null) {
                                                    f6cVar.file_reference = new byte[0];
                                                }
                                                profileActivity4.getMessagesController().k0(f6cVar);
                                                xl7 messagesStorage = profileActivity4.getMessagesStorage();
                                                messagesStorage.a.b(new xj7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                            }
                                            ye5 ye5Var = profileActivity4.r0;
                                            ArrayList arrayList2 = ye5Var.b1;
                                            ArrayList arrayList3 = ye5Var.Z0;
                                            if (realPosition < 0 || realPosition >= arrayList3.size()) {
                                                z = false;
                                            } else {
                                                TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition);
                                                if (photo2 == null || (qi7Var = ye5Var.W0) == null) {
                                                    arrayList3.remove(realPosition);
                                                    ye5Var.Y0.remove(realPosition);
                                                    ye5Var.X0.remove(realPosition);
                                                    ye5Var.a1.remove(realPosition);
                                                    arrayList2.remove(realPosition);
                                                    ye5Var.c1.remove(realPosition);
                                                    ye5Var.d1.remove(realPosition);
                                                    ye5Var.e1.remove(realPosition);
                                                    ye5Var.h1.delete(realPosition);
                                                    ye5Var.f1.remove(realPosition);
                                                    if (realPosition == 0 && !arrayList2.isEmpty()) {
                                                        ye5Var.T0 = (yt5) arrayList2.get(0);
                                                        ye5Var.U0 = null;
                                                        ye5Var.V0 = null;
                                                    }
                                                    ye5Var.H0.g();
                                                    z = arrayList3.isEmpty();
                                                } else {
                                                    qi7Var.e(photo2.id);
                                                    z = true;
                                                }
                                            }
                                            if (z || profileActivity4.r0.getRealCount() <= 0) {
                                                profileActivity4.r0.setVisibility(8);
                                                profileActivity4.i0.setForegroundAlpha(1.0f);
                                                profileActivity4.b0.setVisibility(0);
                                                profileActivity4.L0 = true;
                                                View m = profileActivity4.c.m(0);
                                                if (m != null) {
                                                    profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), h63.h);
                                                    break;
                                                }
                                            }
                                        } else {
                                            profileActivity4.u0.a();
                                            if (profileActivity4.D6 != 0) {
                                                profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                            }
                                            profileActivity4.s2 = (nm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || nm.E1()) ? false : true;
                                            profileActivity4.M2 = null;
                                            profileActivity4.N2 = null;
                                            ye5 ye5Var2 = profileActivity4.r0;
                                            ye5Var2.L0 = true;
                                            ye5Var2.O0 = profileActivity4.O2;
                                            ye5Var2.u1 = null;
                                            ye5Var2.v1 = null;
                                            ye5Var2.setCreateThumbFromParent(false);
                                            profileActivity4.B4(true);
                                            profileActivity4.Z3(false, true);
                                            yv7 notificationCenter = profileActivity4.getNotificationCenter();
                                            int i17 = gj7.A5;
                                            notificationCenter.k(2, Integer.valueOf(gj7.A5));
                                            profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                            profileActivity4.getUserConfig().u(true);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                        profileActivity.showDialog(zeVar3);
                        return;
                    }
                    if (i == 44) {
                        i9 = ((e) profileActivity).currentAccount;
                        nv0.l(i9, profileActivity.h1);
                        return;
                    }
                    if (i == 21) {
                        if (profileActivity.getParentActivity() != null) {
                            if ((Build.VERSION.SDK_INT <= 28 || y21.b) && profileActivity.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                                profileActivity.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                return;
                            }
                            ye5 ye5Var = profileActivity.r0;
                            yt5 D = ye5Var.D(ye5Var.getRealPosition());
                            if (D != null) {
                                boolean z = D.p == 2;
                                i8 = ((e) profileActivity).currentAccount;
                                og4.I(i8);
                                File M = og4.M(D.f, z ? "mp4" : null, true, true);
                                if (z && !M.exists()) {
                                    M = new File(og4.B(0), og4.t("mp4", D.f));
                                }
                                if (M.exists()) {
                                    MediaController.b0(M.toString(), profileActivity.getParentActivity(), 0, null, null, new ta(this, z, (byte) 5));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 30) {
                        profileActivity.presentFragment(new UserInfoActivity());
                        return;
                    }
                    if (i == 40) {
                        uc8 uc8Var = new uc8();
                        uc8Var.L = profileActivity;
                        profileActivity.presentFragment(uc8Var);
                        return;
                    }
                    if (i == 42) {
                        if (nm.g(profileActivity.getMessagesController().S2 + "/" + n6f.p(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))))) {
                            u41.b0(profileActivity).k(false).j();
                            return;
                        }
                        return;
                    }
                    if (i == 43) {
                        profileActivity.presentFragment(new mg1(null));
                        return;
                    }
                    if (i == 31) {
                        profileActivity.presentFragment(new so6(null));
                        return;
                    }
                    if (i != 33) {
                        if (i == 34) {
                            i3 = ((e) profileActivity).currentAccount;
                            if (gj7.w1(i3).B2()) {
                                i6 = ((e) profileActivity).currentAccount;
                                jog.b(i6);
                                return;
                            }
                            int realPosition = profileActivity.r0.getRealPosition();
                            yt5 D2 = profileActivity.r0.D(realPosition);
                            if (D2 != null) {
                                i4 = ((e) profileActivity).currentAccount;
                                og4.I(i4);
                                Drawable[] drawableArr = PhotoViewer.i9;
                                File M2 = og4.M(D2.f, PhotoViewer.p0(D2), true, true);
                                r9 = D2.p == 2;
                                if (r9) {
                                    yt5 G = profileActivity.r0.G(realPosition);
                                    i5 = ((e) profileActivity).currentAccount;
                                    og4.I(i5);
                                    str = og4.M(G == null ? null : G.f, PhotoViewer.p0(G), true, true).getAbsolutePath();
                                } else {
                                    str = null;
                                }
                                profileActivity.u0.p(M2.getAbsolutePath(), str, r9);
                                return;
                            }
                            return;
                        }
                        if (i != 35) {
                            if (i == 36) {
                                profileActivity.u3();
                                return;
                            }
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(0, profileActivity.D0, profileActivity.getParentActivity());
                        ye5 ye5Var2 = profileActivity.r0;
                        yt5 D3 = ye5Var2.D(ye5Var2.getRealPosition());
                        if (D3 != null) {
                            byte b5 = D3.p;
                            ze zeVar4 = alertDialog$Builder4.a;
                            if (b5 == 2) {
                                r6 = 0;
                                zeVar4.V = ki6.M0(2131754036, null);
                                zeVar4.X = ki6.M0(2131754038, null);
                            } else {
                                r6 = 0;
                                zeVar4.V = ki6.M0(2131754047, null);
                                zeVar4.X = ki6.M0(2131754049, null);
                            }
                            alertDialog$Builder4.j(ki6.M0(2131751521, r6), new re(this) { // from class: oz8
                                public final /* synthetic */ qz8 b;

                                {
                                    this.b = this;
                                }

                                /* JADX WARN: Incorrect condition in loop: B:85:0x0276 */
                                @Override // re
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void u(ze zeVar32, int i132) {
                                    jr5 jr5Var;
                                    jr5 jr5Var2;
                                    jr5 jr5Var3;
                                    jr5 jr5Var4;
                                    int i14;
                                    int i15;
                                    boolean z2;
                                    qi7 qi7Var;
                                    TLRPC.Photo photo;
                                    byte b52 = b;
                                    qz8 qz8Var = this.b;
                                    switch (b52) {
                                        case 0:
                                            ArrayList arrayList = new ArrayList();
                                            ProfileActivity profileActivity2 = qz8Var.b;
                                            arrayList.add(Integer.valueOf((int) profileActivity2.j1));
                                            profileActivity2.getMessagesController().m4.e(arrayList, profileActivity2.i1);
                                            profileActivity2.M1 = (byte) 0;
                                            jr5Var = ((e) profileActivity2).parentLayout;
                                            if (jr5Var != null) {
                                                jr5Var2 = ((e) profileActivity2).parentLayout;
                                                if (jr5Var2.getFragmentStack() != null) {
                                                    for (int i16 = 0; i16 < jr5Var3.getFragmentStack().size(); i16++) {
                                                        jr5Var4 = ((e) profileActivity2).parentLayout;
                                                        e eVar = (e) jr5Var4.getFragmentStack().get(i16);
                                                        if ((eVar instanceof yv1) && ((yv1) eVar).b() == profileActivity2.j1) {
                                                            eVar.removeSelfFromStack();
                                                        }
                                                    }
                                                }
                                            }
                                            profileActivity2.finishFragment();
                                            Activity parentActivity2 = profileActivity2.getParentActivity();
                                            if (parentActivity2 != null) {
                                                new u41(h31.a(parentActivity2), profileActivity2.D0).Q(R.raw.ic_delete, 36, ki6.J0(1, "TopicsDeleted")).j();
                                            }
                                            zeVar32.dismiss();
                                            break;
                                        case 1:
                                            ProfileActivity profileActivity3 = qz8Var.b;
                                            i14 = ((e) profileActivity3).currentAccount;
                                            if (gj7.w1(i14).B2()) {
                                                i15 = ((e) profileActivity3).currentAccount;
                                                jog.b(i15);
                                                break;
                                            } else {
                                                profileActivity3.m1 = true;
                                                profileActivity3.getSecretChatHelper().A(profileActivity3.getParentActivity(), profileActivity3.getMessagesController().b2(Long.valueOf(profileActivity3.h1)));
                                                break;
                                            }
                                        default:
                                            ProfileActivity profileActivity4 = qz8Var.b;
                                            int realPosition2 = profileActivity4.r0.getRealPosition();
                                            TLRPC.Photo F = profileActivity4.r0.F(realPosition2);
                                            rzc rzcVar = profileActivity4.z2;
                                            if (profileActivity4.M2 == null || realPosition2 != 0) {
                                                if (profileActivity4.E5 && F != null && rzcVar != null && (photo = rzcVar.fallback_photo) != null && photo.id == F.id) {
                                                    rzcVar.fallback_photo = null;
                                                    rzcVar.flags &= -4194305;
                                                    profileActivity4.getMessagesStorage().q2(rzcVar, true);
                                                    profileActivity4.B4(false);
                                                }
                                                if (profileActivity4.r0.getRealCount() == 1) {
                                                    profileActivity4.Q3(true);
                                                }
                                                if (F == null || profileActivity4.r0.getRealPosition() == 0) {
                                                    TLRPC.Photo F2 = profileActivity4.r0.F(1);
                                                    if (F2 != null) {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhoto();
                                                        TLRPC.PhotoSize y = og4.y(F2.sizes, 90, false, null, false);
                                                        TLRPC.PhotoSize y2 = og4.y(F2.sizes, 1000, false, null, false);
                                                        if (y != null && y2 != null) {
                                                            profileActivity4.getUserConfig().f().photo.photo_small = y.location;
                                                            profileActivity4.getUserConfig().f().photo.photo_big = y2.location;
                                                        }
                                                    } else {
                                                        profileActivity4.getUserConfig().f().photo = new TLRPC.TL_userProfilePhotoEmpty();
                                                    }
                                                    profileActivity4.getMessagesController().k0(null);
                                                } else {
                                                    f6c f6cVar = new f6c((byte) 0);
                                                    f6cVar.id = F.id;
                                                    f6cVar.access_hash = F.access_hash;
                                                    byte[] bArr = F.file_reference;
                                                    f6cVar.file_reference = bArr;
                                                    if (bArr == null) {
                                                        f6cVar.file_reference = new byte[0];
                                                    }
                                                    profileActivity4.getMessagesController().k0(f6cVar);
                                                    xl7 messagesStorage = profileActivity4.getMessagesStorage();
                                                    messagesStorage.a.b(new xj7(messagesStorage, profileActivity4.h1, F.id, (byte) 0));
                                                }
                                                ye5 ye5Var3 = profileActivity4.r0;
                                                ArrayList arrayList2 = ye5Var3.b1;
                                                ArrayList arrayList3 = ye5Var3.Z0;
                                                if (realPosition2 < 0 || realPosition2 >= arrayList3.size()) {
                                                    z2 = false;
                                                } else {
                                                    TLRPC.Photo photo2 = (TLRPC.Photo) arrayList3.get(realPosition2);
                                                    if (photo2 == null || (qi7Var = ye5Var3.W0) == null) {
                                                        arrayList3.remove(realPosition2);
                                                        ye5Var3.Y0.remove(realPosition2);
                                                        ye5Var3.X0.remove(realPosition2);
                                                        ye5Var3.a1.remove(realPosition2);
                                                        arrayList2.remove(realPosition2);
                                                        ye5Var3.c1.remove(realPosition2);
                                                        ye5Var3.d1.remove(realPosition2);
                                                        ye5Var3.e1.remove(realPosition2);
                                                        ye5Var3.h1.delete(realPosition2);
                                                        ye5Var3.f1.remove(realPosition2);
                                                        if (realPosition2 == 0 && !arrayList2.isEmpty()) {
                                                            ye5Var3.T0 = (yt5) arrayList2.get(0);
                                                            ye5Var3.U0 = null;
                                                            ye5Var3.V0 = null;
                                                        }
                                                        ye5Var3.H0.g();
                                                        z2 = arrayList3.isEmpty();
                                                    } else {
                                                        qi7Var.e(photo2.id);
                                                        z2 = true;
                                                    }
                                                }
                                                if (z2 || profileActivity4.r0.getRealCount() <= 0) {
                                                    profileActivity4.r0.setVisibility(8);
                                                    profileActivity4.i0.setForegroundAlpha(1.0f);
                                                    profileActivity4.b0.setVisibility(0);
                                                    profileActivity4.L0 = true;
                                                    View m = profileActivity4.c.m(0);
                                                    if (m != null) {
                                                        profileActivity4.a.C0(0, m.getTop() - profileActivity4.r2(), h63.h);
                                                        break;
                                                    }
                                                }
                                            } else {
                                                profileActivity4.u0.a();
                                                if (profileActivity4.D6 != 0) {
                                                    profileActivity4.getConnectionsManager().cancelRequest(profileActivity4.D6, true);
                                                }
                                                profileActivity4.s2 = (nm.S1() || profileActivity4.r2 || !profileActivity4.i0.getImageReceiver().D() || nm.E1()) ? false : true;
                                                profileActivity4.M2 = null;
                                                profileActivity4.N2 = null;
                                                ye5 ye5Var22 = profileActivity4.r0;
                                                ye5Var22.L0 = true;
                                                ye5Var22.O0 = profileActivity4.O2;
                                                ye5Var22.u1 = null;
                                                ye5Var22.v1 = null;
                                                ye5Var22.setCreateThumbFromParent(false);
                                                profileActivity4.B4(true);
                                                profileActivity4.Z3(false, true);
                                                yv7 notificationCenter = profileActivity4.getNotificationCenter();
                                                int i17 = gj7.A5;
                                                notificationCenter.k(2, Integer.valueOf(gj7.A5));
                                                profileActivity4.getNotificationCenter().k(49, new Object[0]);
                                                profileActivity4.getUserConfig().u(true);
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            alertDialog$Builder4.g(ki6.M0(2131752532, r6), r6);
                            profileActivity.showDialog(zeVar4);
                            TextView textView4 = (TextView) zeVar4.d(-1);
                            if (textView4 != null) {
                                cke.X(textView4, aje.k7, profileActivity.D0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int realPosition2 = profileActivity.r0.getRealPosition();
                    TLRPC.Photo F = profileActivity.r0.F(realPosition2);
                    if (F != null) {
                        ye5 ye5Var3 = profileActivity.r0;
                        ArrayList arrayList = ye5Var3.f1;
                        ArrayList arrayList2 = ye5Var3.e1;
                        ArrayList arrayList3 = ye5Var3.d1;
                        ArrayList arrayList4 = ye5Var3.c1;
                        ArrayList arrayList5 = ye5Var3.a1;
                        ArrayList arrayList6 = ye5Var3.Y0;
                        ArrayList arrayList7 = ye5Var3.b1;
                        ArrayList arrayList8 = ye5Var3.Z0;
                        qi7 qi7Var = ye5Var3.W0;
                        if (qi7Var != null) {
                            qi7Var.c(realPosition2);
                        } else if (realPosition2 > 0 && realPosition2 < arrayList8.size()) {
                            ye5Var3.g1++;
                            TLRPC.Photo photo = (TLRPC.Photo) arrayList8.get(realPosition2);
                            arrayList8.remove(realPosition2);
                            arrayList8.add(0, photo);
                            String str2 = (String) arrayList6.get(realPosition2);
                            arrayList6.remove(realPosition2);
                            arrayList6.add(0, str2);
                            ArrayList arrayList9 = ye5Var3.X0;
                            arrayList9.add(0, (String) arrayList9.remove(realPosition2));
                            yt5 yt5Var = (yt5) arrayList5.get(realPosition2);
                            arrayList5.remove(realPosition2);
                            arrayList5.add(0, yt5Var);
                            yt5 yt5Var2 = (yt5) arrayList7.get(realPosition2);
                            arrayList7.remove(realPosition2);
                            arrayList7.add(0, yt5Var2);
                            yt5 yt5Var3 = (yt5) arrayList4.get(realPosition2);
                            arrayList4.remove(realPosition2);
                            arrayList4.add(0, yt5Var3);
                            w8f w8fVar = (w8f) arrayList3.get(realPosition2);
                            arrayList3.remove(realPosition2);
                            arrayList3.add(0, w8fVar);
                            Integer num = (Integer) arrayList2.get(realPosition2);
                            arrayList2.remove(realPosition2);
                            arrayList2.add(0, num);
                            Float f = (Float) arrayList.get(realPosition2);
                            arrayList.remove(realPosition2);
                            arrayList.add(0, f);
                            ye5Var3.T0 = (yt5) arrayList7.get(0);
                        }
                        c9e c9eVar = new c9e();
                        f6c f6cVar = new f6c((byte) 0);
                        c9eVar.id = f6cVar;
                        f6cVar.id = F.id;
                        f6cVar.access_hash = F.access_hash;
                        f6cVar.file_reference = F.file_reference;
                        b6f userConfig = profileActivity.getUserConfig();
                        profileActivity.getConnectionsManager().sendRequest(c9eVar, new zv8(this, userConfig, F, (byte) 5));
                        profileActivity.P.m(profileActivity.h1, F.video_sizes.isEmpty() ? null : 1, 22);
                        qzc b25 = profileActivity.getMessagesController().b2(Long.valueOf(userConfig.n));
                        TLRPC.PhotoSize y = og4.y(F.sizes, 800, false, null, false);
                        if (b25 != null) {
                            TLRPC.PhotoSize y2 = og4.y(F.sizes, 90, false, null, false);
                            TLRPC.UserProfilePhoto userProfilePhoto = b25.photo;
                            userProfilePhoto.photo_id = F.id;
                            userProfilePhoto.photo_small = y2.location;
                            userProfilePhoto.photo_big = y.location;
                            userConfig.v(b25);
                            userConfig.u(true);
                            i7 = ((e) profileActivity).currentAccount;
                            yv7.f(i7).k(yv7.l0, new Object[0]);
                            profileActivity.B4(true);
                        }
                        ye5 ye5Var4 = profileActivity.r0;
                        ye5Var4.H0.g();
                        ye5Var4.L();
                        return;
                    }
                    return;
                }
                i2 = 16;
            }
            profileActivity.o3(i == i2);
        }
    }
}

// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class t82 extends zf9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public t82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ei3 ei3Var = new ei3();
        ei3Var.a = fi6.M0(2131743727, null);
        ei3Var.b = fi6.M0(2131743719, null);
        ei3Var.c = (byte) 0;
        ei3Var.d = (byte) 0;
        ei3Var.e = true;
        ei3Var.f = false;
        ei3Var.g = (byte) 0;
        ei3Var.h = currentTimeMillis;
        ei3Var.i = false;
        ei3Var.j = false;
        ei3Var.k = 2;
        arrayList.add(ei3Var);
        ei3 ei3Var2 = new ei3();
        ei3Var2.a = fi6.M0(2131743726, null);
        ei3Var2.b = fi6.M0(2131743718, null);
        ei3Var2.c = (byte) 1;
        ei3Var2.d = (byte) 2;
        ei3Var2.e = false;
        ei3Var2.f = false;
        ei3Var2.g = (byte) 0;
        ei3Var2.h = currentTimeMillis - 3600;
        ei3Var2.i = false;
        ei3Var2.j = false;
        ei3Var2.k = -1;
        arrayList.add(ei3Var2);
        ei3 ei3Var3 = new ei3();
        ei3Var3.a = fi6.M0(2131743725, null);
        ei3Var3.b = fi6.M0(2131743717, null);
        ei3Var3.c = (byte) 2;
        ei3Var3.d = (byte) 3;
        ei3Var3.e = false;
        ei3Var3.f = true;
        ei3Var3.g = (byte) 0;
        ei3Var3.h = currentTimeMillis - 7200;
        ei3Var3.i = false;
        ei3Var3.j = true;
        ei3Var3.k = -1;
        arrayList.add(ei3Var3);
        ei3 ei3Var4 = new ei3();
        ei3Var4.a = fi6.M0(2131743724, null);
        ei3Var4.b = fi6.M0(2131743716, null);
        ei3Var4.c = (byte) 3;
        ei3Var4.d = (byte) 0;
        ei3Var4.e = false;
        ei3Var4.f = false;
        ei3Var4.g = (byte) 2;
        ei3Var4.h = currentTimeMillis - 10800;
        ei3Var4.i = false;
        ei3Var4.j = false;
        ei3Var4.k = -1;
        arrayList.add(ei3Var4);
        ei3 ei3Var5 = new ei3();
        ei3Var5.a = fi6.M0(2131743723, null);
        ei3Var5.b = fi6.M0(2131743715, null);
        ei3Var5.c = (byte) 4;
        ei3Var5.d = (byte) 0;
        ei3Var5.e = false;
        ei3Var5.f = false;
        ei3Var5.g = (byte) 1;
        ei3Var5.h = currentTimeMillis - 14400;
        ei3Var5.i = false;
        ei3Var5.j = false;
        ei3Var5.k = 2;
        arrayList.add(ei3Var5);
        ei3 ei3Var6 = new ei3();
        ei3Var6.a = fi6.M0(2131743722, null);
        ei3Var6.b = fi6.M0(2131743714, null);
        ei3Var6.c = (byte) 5;
        ei3Var6.d = (byte) 0;
        ei3Var6.e = false;
        ei3Var6.f = false;
        ei3Var6.g = (byte) 0;
        ei3Var6.h = currentTimeMillis - 18000;
        ei3Var6.i = false;
        ei3Var6.j = false;
        ei3Var6.k = -1;
        arrayList.add(ei3Var6);
        ei3 ei3Var7 = new ei3();
        ei3Var7.a = fi6.M0(2131743721, null);
        ei3Var7.b = fi6.M0(2131743713, null);
        ei3Var7.c = (byte) 6;
        ei3Var7.d = (byte) 0;
        ei3Var7.e = false;
        ei3Var7.f = false;
        ei3Var7.g = (byte) 0;
        ei3Var7.h = currentTimeMillis - 21600;
        ei3Var7.i = true;
        ei3Var7.j = false;
        ei3Var7.k = -1;
        arrayList.add(ei3Var7);
        ei3 ei3Var8 = new ei3();
        ei3Var8.a = fi6.M0(2131743720, null);
        ei3Var8.b = fi6.M0(2131743712, null);
        ei3Var8.c = (byte) 0;
        ei3Var8.d = (byte) 0;
        ei3Var8.e = false;
        ei3Var8.f = false;
        ei3Var8.g = (byte) 0;
        ei3Var8.h = currentTimeMillis - 25200;
        ei3Var8.i = true;
        ei3Var8.j = false;
        ei3Var8.k = -1;
        arrayList.add(ei3Var8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void G(bh9 bh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        CharSequence M0;
        ArrayList arrayList;
        int i21;
        int i22;
        int i23;
        ArrayList arrayList2;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z;
        int i28;
        int i29;
        int i30;
        int i31 = bh9Var.f;
        if (i31 == 0) {
            tl5 tl5Var = (tl5) bh9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                tl5Var.setText(fi6.M0(2131747551, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                tl5Var.setText(fi6.M0(2131748940, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                tl5Var.setText(fi6.M0(2131750844, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                tl5Var.setText(fi6.M0(2131747533, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                tl5Var.setText(fi6.M0(2131745757, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                tl5Var.setText(fi6.M0(2131742833, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                tl5Var.setText(fi6.M0(2131753719, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    tl5Var.setText(fi6.M0(2131744970, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            tub tubVar = (tub) bh9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = ij7.s1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                tubVar.f(fi6.M0(2131748936, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                tubVar.f(fi6.M0(2131748935, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                tubVar.f(fi6.M0(2131748937, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                tubVar.g(fi6.M0(2131748939, null), fi6.M0(2131748938, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                tubVar.f(fi6.M0(2131751749, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                tubVar.f(fi6.M0(2131746870, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                tubVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                tubVar.g(fi6.M0(2131747518, "NotificationsService"), fi6.M0(2131747515, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.H3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                tubVar.g(fi6.M0(2131747517, "NotificationsServiceConnection"), fi6.M0(2131747516, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.I3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                tubVar.f(fi6.M0(2131753717, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                tubVar.f(fi6.M0(2131753718, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                tubVar.f(fi6.M0(2131753716, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                tubVar.f(fi6.M0(2131748934, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                tubVar.f(fi6.M0(2131743172, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                tubVar.f(fi6.M0(2131754287, "AllAccounts"), ij7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            avb avbVar = (avb) bh9Var.a;
            avbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                avbVar.a(fi6.M0(2131745751, "ResetAllNotifications"), fi6.M0(2131743444, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    fvb fvbVar = (fvb) bh9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        fvbVar.setText(fi6.M0(2131744969, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            nwb nwbVar = (nwb) bh9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = ij7.s1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", fi6.M0(2131751558, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = fi6.M0(2131747797, "NoSound");
                }
                nwbVar.c(fi6.M0(2131742795, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    nwbVar.c(fi6.M0(2131745915, "RepeatNotifications"), i32 == 0 ? fi6.M0(2131745914, "RepeatNotificationsNever") : i32 < 60 ? fi6.G(i32, "Minutes", new Object[0]) : fi6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                nwbVar.c(fi6.M0(2131743172, "Vibrate"), fi6.M0(2131743171, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                nwbVar.c(fi6.M0(2131743172, "Vibrate"), fi6.M0(2131745000, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                nwbVar.c(fi6.M0(2131743172, "Vibrate"), fi6.M0(2131743170, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                nwbVar.c(fi6.M0(2131743172, "Vibrate"), fi6.M0(2131748441, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                nwbVar.c(fi6.M0(2131743172, "Vibrate"), fi6.M0(2131747463, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        zw7 zw7Var = (zw7) bh9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = ij7.s1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = fi6.M0(2131747520, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = fi6.M0(2131747574, null);
                    NotificationsSettingsActivity notificationsSettingsActivity5 = (NotificationsSettingsActivity) this.e;
                    ArrayList arrayList3 = notificationsSettingsActivity5.h;
                    ArrayList arrayList4 = notificationsSettingsActivity5.n;
                    if (sharedPreferences3.getBoolean("EnableAllStories", false)) {
                        i34 = 0;
                    }
                    i23 = R.drawable.msg_menu_stories;
                    i21 = i34;
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                } else {
                    i20 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                    if (i == i20) {
                        M0 = fi6.M0(2131747578, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = fi6.M0(2131747563, null);
                        arrayList = ((NotificationsSettingsActivity) this.e).f;
                        i21 = sharedPreferences3.getInt("EnableChannel2", 0);
                        i22 = R.drawable.msg_channel;
                    }
                }
                i24 = i21 >= currentTime ? 1 : 0;
                if (i24 == 0 || i21 - 31536000 >= currentTime) {
                    i25 = 0;
                    i26 = 0;
                } else {
                    i26 = 0;
                    i25 = 2;
                }
                StringBuilder sb = new StringBuilder();
                i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                CharSequence charSequence = M0;
                if (i == i27) {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        i24 = i21 < currentTime ? 1 : i26;
                        if (i24 != 0) {
                            sb.append(fi6.M0(2131747534, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(fi6.M0(2131747536, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = fi6.e1(i21);
                            sb.append(fi6.a0("NotificationsOffUntil", null, 2131747535, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(fi6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(fi6.M0(2131743817, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(fi6.M0(2131747536, "NotificationsOff"));
                        } else {
                            sb.append(fi6.M0(2131747534, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(fi6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(fi6.M0(2131747536, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(fi6.M0(2131747577, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(fi6.M0(2131747576, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                zw7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = fi6.M0(2131747549, null);
            arrayList = ((NotificationsSettingsActivity) this.e).e;
            i21 = sharedPreferences3.getInt("EnableGroup2", 0);
            i22 = R.drawable.msg_groups;
        }
        i23 = i22;
        arrayList2 = null;
        if (i21 >= currentTime) {
        }
        if (i24 == 0) {
        }
        i25 = 0;
        i26 = 0;
        StringBuilder sb2 = new StringBuilder();
        i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        CharSequence charSequence2 = M0;
        if (i == i27) {
        }
        i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        zw7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(bh9 bh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = bh9Var.f;
        View view = bh9Var.a;
        boolean z = true;
        if (i9 == 0) {
            tub tubVar = (tub) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                tubVar.f(fi6.M0(2131743431, null), doa.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                tubVar.f(fi6.M0(2131745481, null), doa.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = fi6.M0(2131742718, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    tubVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = fi6.M0(2131742719, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            tubVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            nwb nwbVar = (nwb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                nwbVar.b(fi6.M0(2131752519, null), true);
                if (doa.r.isEmpty()) {
                    int i10 = vxb.y6;
                    nwbVar.setTag(Integer.valueOf(i10));
                    xyb.X(nwbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = vxb.A6;
                    nwbVar.setTag(Integer.valueOf(i11));
                    xyb.X(nwbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = doa.x;
                nwbVar.c(fi6.M0(2131753786, null), i12 == 0 ? fi6.a0("AutoLockDisabled", null, 2131753785, new Object[0]) : i12 < 3600 ? fi6.a0("AutoLockInTime", null, 2131753784, fi6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? fi6.a0("AutoLockInTime", null, 2131753784, fi6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : fi6.a0("AutoLockInTime", null, 2131753784, fi6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = vxb.A6;
                nwbVar.setTag(Integer.valueOf(i13));
                xyb.X(nwbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                nwbVar.b(fi6.M0(2131751392, null), false);
                int i14 = vxb.k7;
                nwbVar.setTag(Integer.valueOf(i14));
                xyb.X(nwbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    d78 d78Var = (d78) view;
                    d78Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    d78Var.a.d();
                    return;
                }
                return;
            }
            tl5 tl5Var = (tl5) view;
            tl5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                tl5Var.setText(fi6.M0(2131745483, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    tl5Var.setText(fi6.M0(2131742631, null));
                    return;
                }
                return;
            }
        }
        fvb fvbVar = (fvb) view;
        if (i == passcodeActivity.H) {
            fvbVar.setText(fi6.M0(2131747297, null));
            fvbVar.setBackground(null);
            fvbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            fvbVar.setText(fi6.M0(2131753783, null));
            fvbVar.getTextView().setGravity(fi6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            fvbVar.setText(fi6.M0(2131742630, null));
            fvbVar.getTextView().setGravity(fi6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            fvbVar.setText(fi6.M0(2131745482, null));
            fvbVar.getTextView().setGravity(fi6.a0 ? 5 : 3);
        }
    }

    private final void I(bh9 bh9Var, int i) {
        oh8 oh8Var = (oh8) this.e;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                yg8 yg8Var = (yg8) view;
                yg8Var.setTag(Integer.valueOf(i));
                if (i == oh8Var.E) {
                    yg8Var.a(oh8Var.O, fi6.M0(2131743670, null));
                    return;
                } else {
                    if (i == oh8Var.F) {
                        yg8Var.a(oh8Var.P, fi6.M0(2131743671, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        zg8 zg8Var = (zg8) view;
        zg8Var.setTag(Integer.valueOf(i));
        if (i == oh8Var.b) {
            zg8Var.a(fi6.M0(2131751085, null), 0, oh8Var.H);
            return;
        }
        if (i == oh8Var.r) {
            zg8Var.a(fi6.M0(2131749023, null), -100, oh8Var.Q);
            return;
        }
        if (i == oh8Var.d) {
            zg8Var.a(fi6.M0(2131751728, null), -100, oh8Var.J);
            return;
        }
        if (i == oh8Var.c) {
            zg8Var.a(fi6.M0(2131750816, null), -100, oh8Var.I);
            return;
        }
        if (i == oh8Var.f) {
            zg8Var.a(fi6.M0(2131742406, null), -100, oh8Var.K);
            return;
        }
        if (i == oh8Var.e) {
            zg8Var.a(fi6.M0(2131745587, null), -100, oh8Var.L);
            return;
        }
        if (i == oh8Var.w) {
            zg8Var.a(fi6.M0(2131743079, null), 0, oh8Var.S);
            return;
        }
        if (i == oh8Var.s) {
            zg8Var.a(fi6.M0(2131745099, null), -100, oh8Var.R);
            return;
        }
        if (i == oh8Var.x) {
            zg8Var.a(fi6.M0(2131749262, null), 0, oh8Var.T);
            return;
        }
        if (i == oh8Var.y) {
            zg8Var.a(fi6.M0(2131745001, null), 0, oh8Var.V);
        } else if (i == oh8Var.h) {
            zg8Var.a(fi6.M0(2131750805, null), 0, oh8Var.M);
        } else if (i == oh8Var.n) {
            zg8Var.a(fi6.M0(2131744927, null), 0, oh8Var.N);
        }
    }

    private final void J(bh9 bh9Var, int i) {
        boolean Q0;
        wh8 wh8Var = (wh8) this.e;
        gu6 gu6Var = wh8Var.K;
        ArrayList arrayList = wh8Var.n;
        ArrayList arrayList2 = wh8Var.c;
        HashMap hashMap = wh8Var.b;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            qg8 qg8Var = (qg8) view;
            qg8Var.setItemSize(wh8Var.S);
            mf0 imageView = qg8Var.getImageView();
            qg8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (gu6Var != null) {
                qu6 qu6Var = (qu6) gu6Var.e.get(i);
                qg8Var.g(qu6Var, arrayList2.size() > 1, true, false, false);
                int i3 = qu6Var.C;
                qg8Var.d(wh8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(qu6Var.I);
            } else {
                uu6 uu6Var = (uu6) wh8Var.f.get(i);
                qg8Var.h(uu6Var);
                qg8Var.getVideoInfoContainer().setVisibility(4);
                qg8Var.d(wh8Var.e ? arrayList2.indexOf(uu6Var.B) : -1, hashMap.containsKey(uu6Var.B), false);
                Q0 = PhotoViewer.Q0(uu6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            qg8Var.getCheckBox().setVisibility((wh8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = wh8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            qu6 qu6Var2 = (qu6) gu6Var.e.get(i);
            foa foaVar = (foa) view;
            foaVar.setPhotoEntry(qu6Var2);
            foaVar.b(hashMap.containsKey(Integer.valueOf(qu6Var2.C)), false);
            foaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            pub pubVar = (pub) view;
            if (i < arrayList.size()) {
                pubVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                pubVar.o(R.drawable.msg_clear_recent, fi6.M0(2131752026, null), false);
            }
        }
    }

    private final void K(bh9 bh9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        bi8 bi8Var = (bi8) bh9Var.a;
        int M = bm.M(85.0f);
        int M2 = i != 0 ? bm.M(6.0f) : 0;
        bi8Var.f = M;
        yi2 yi2Var = bi8Var.c;
        mf0 mf0Var = bi8Var.a;
        ai8 ai8Var = bi8Var.e;
        bi8Var.h = M2;
        ((FrameLayout.LayoutParams) bi8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) mf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) ai8Var.getLayoutParams()).rightMargin = M2;
        mf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof qu6)) {
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                bi8Var.setTag(uu6Var);
                bi8Var.setImage(uu6Var);
                ai8Var.setVisibility(4);
                yi2Var.a.f(-1, true, false);
                yi2Var.setVisibility(0);
                return;
            }
            return;
        }
        qu6 qu6Var = (qu6) obj;
        int i2 = qu6Var.C;
        bi8Var.setTag(qu6Var);
        ai8Var.setVisibility(4);
        String str = qu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (qu6Var.I != null) {
            mf0Var.s(qu6Var.J, qu6Var.K, true);
            if (!qu6Var.b || qu6Var.d()) {
                StringBuilder l = ms9.l(i2, "thumb://", ":");
                l.append(qu6Var.I);
                mf0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                ai8Var.setVisibility(0);
                bi8Var.d.setText(bm.h0(qu6Var.E, false, false));
                mf0Var.p("vthumb://" + i2 + ":" + qu6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            mf0Var.setImageResource(R.drawable.nophotos);
        }
        yi2Var.a.f(-1, true, false);
        yi2Var.setVisibility(0);
    }

    private final void L(bh9 bh9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = bh9Var.f;
        View view = bh9Var.a;
        switch (i4) {
            case 1:
                nwb nwbVar = (nwb) view;
                xyb.X(nwbVar.getTextView(), vxb.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    nwbVar.b(fi6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    xyb.X(nwbVar.getTextView(), vxb.j7, null);
                    nwbVar.b(fi6.M0(2131751539, null), false);
                    break;
                }
                break;
            case 2:
                tl5 tl5Var = (tl5) view;
                if (i == proxyListActivity.h) {
                    tl5Var.setText(fi6.M0(2131746247, null));
                    break;
                }
                break;
            case 3:
                tub tubVar = (tub) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    tubVar.f(fi6.M0(2131743341, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    tubVar.f(fi6.M0(2131743343, null), doa.W0, true);
                    break;
                }
                break;
            case 4:
                fvb fvbVar = (fvb) view;
                if (i == proxyListActivity.y) {
                    fvbVar.setText(fi6.M0(2131746245, null));
                    break;
                }
                break;
            case 5:
                j69 j69Var = (j69) view;
                coa coaVar = (coa) arrayList2.get(i - proxyListActivity.n);
                j69Var.setProxy(coaVar);
                j69Var.setChecked(doa.x1 == coaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                j69Var.h = contains;
                j69Var.f.a(contains, false);
                j69Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    mwa mwaVar = (mwa) view;
                    ArrayList arrayList3 = new ArrayList(k69.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = fi6.a0(null, null, 2131746244, arrayList3.get(i5));
                    }
                    mwaVar.setCallback(new fd8((byte) 14));
                    mwaVar.b(doa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(bh9 bh9Var, int i) {
        tob tobVar = (tob) bh9Var.a;
        uob uobVar = (uob) this.d;
        ArrayList arrayList = uobVar.x;
        String str = arrayList == null ? null : ((iy6) arrayList.get(i)).a;
        int direction = uobVar.getDirection();
        int i2 = tob.h;
        tobVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            tobVar.setImageDrawable(oy3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = tobVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    tobVar.setImageDrawable(qm.m(wkc.t0, parseLong, null, tobVar.f.d()));
                }
            } catch (Exception unused) {
                tobVar.setImageDrawable(null);
            }
        }
        if (tobVar.d != direction) {
            tobVar.d = direction;
            tobVar.requestLayout();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = bh9Var.b();
                v82 v82Var = (v82) obj;
                if (b2 == v82Var.G0 || b2 == v82Var.S0 || b2 == v82Var.N0 || b2 == v82Var.R0 || b2 == v82Var.O0 || b2 == v82Var.T0 || b2 == v82Var.P0 || b2 == v82Var.Q0 || b2 == v82Var.U0 || b2 == v82Var.V0 || b2 == v82Var.Z0.b || b2 == v82Var.Y0.b || b2 == v82Var.X0) {
                    break;
                }
                break;
            case 1:
                int b3 = bh9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i = dataAutoDownloadActivity.photosRow;
                if (b3 != i) {
                    i2 = dataAutoDownloadActivity.videosRow;
                    if (b3 != i2) {
                        i3 = dataAutoDownloadActivity.filesRow;
                        if (b3 != i3) {
                            i4 = dataAutoDownloadActivity.storiesRow;
                            if (b3 != i4) {
                            }
                        }
                    }
                }
                break;
            case 2:
                int b4 = bh9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s) {
                    i5 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b4 != i5 && b4 != dataSettingsActivity.w) {
                        i6 = dataSettingsActivity.proxyRow;
                        if (b4 != i6) {
                            i7 = dataSettingsActivity.clearDraftsRow;
                            if (b4 != i7 && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n) {
                                i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                                if (b4 != i8) {
                                    i9 = dataSettingsActivity.saveToGalleryPeerRow;
                                    if (b4 != i9) {
                                        i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                                        if (b4 != i10) {
                                            i11 = dataSettingsActivity.resetDownloadRow;
                                            if (b4 != i11) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 5:
                if (zs8.G(3)[bh9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = bh9Var.b();
                mo6 mo6Var = (mo6) obj;
                if (b5 == mo6Var.c || b5 == mo6Var.d || b5 == mo6Var.e || b5 == mo6Var.f || b5 == mo6Var.h || b5 == mo6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = bh9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.E && b6 != notificationsSettingsActivity.F && b6 != notificationsSettingsActivity.L && b6 != notificationsSettingsActivity.N && b6 != notificationsSettingsActivity.T && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.M && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.G && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.U && b6 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 8:
                int b7 = bh9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i12 = passcodeActivity.fingerprintRow;
                if (b7 != i12) {
                    i13 = passcodeActivity.autoLockRow;
                    if (b7 != i13 && b7 != passcodeActivity.O) {
                        i14 = passcodeActivity.changePasscodeRow;
                        if (b7 != i14) {
                            i15 = passcodeActivity.disablePasscodeRow;
                            if (b7 != i15 && b7 != passcodeActivity.K && b7 != passcodeActivity.L) {
                            }
                        }
                    }
                }
                break;
            case 11:
                wh8 wh8Var = (wh8) obj;
                if (wh8Var.K == null) {
                    if (TextUtils.isEmpty(wh8Var.w)) {
                        if (bh9Var.f != 3) {
                        }
                    } else if (bh9Var.b() >= wh8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = bh9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (bh9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (bh9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        yua yuaVar;
        yua yuaVar2;
        yua yuaVar3;
        yua yuaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        yuaVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = yuaVar.M();
        if (size <= 0) {
            if (M) {
                yuaVar2 = ((e) proxyListActivity).simpleActionBar;
                yuaVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        yuaVar3 = ((e) proxyListActivity).simpleActionBar;
        yuaVar3.Y(size, M);
        if (M) {
            return;
        }
        yuaVar4 = ((e) proxyListActivity).simpleActionBar;
        yuaVar4.f0();
        int i2 = proxyListActivity.n;
        n(i2, proxyListActivity.r - i2, 2);
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.F.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        coa coaVar = (coa) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(coaVar)) {
            arrayList.remove(coaVar);
        } else {
            arrayList.add(coaVar);
        }
        h(i, 1);
        E();
    }

    @Override // fg9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((v82) obj).c1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).U;
            case 3:
                return ((dk4) obj).h.size();
            case 4:
                int size = ((yk4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((gp4) obj).F.size();
            case 6:
                return ((mo6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                if (((jg8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((oh8) obj).G;
            case 11:
                wh8 wh8Var = (wh8) obj;
                ArrayList arrayList = wh8Var.n;
                ArrayList arrayList2 = wh8Var.f;
                gu6 gu6Var = wh8Var.K;
                if (gu6Var != null) {
                    return gu6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!wh8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(wh8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ul8 ul8Var = photoViewer.d;
                if (ul8Var == null || ul8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return zj6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((uob) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((usc) obj).h.size();
        }
    }

    @Override // fg9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((dk4) obj).m0.get(i);
                break;
            case 10:
            case 11:
                return i;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                i3 = proxyListActivity.proxyAddRow;
                if (i == i3) {
                    return -3L;
                }
                i4 = proxyListActivity.useProxyRow;
                if (i == i4) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.E) {
                    return -8L;
                }
                if (i == proxyListActivity.w) {
                    return -9L;
                }
                if (i == proxyListActivity.x) {
                    return -10L;
                }
                if (i == proxyListActivity.y) {
                    return -11L;
                }
                if (i < proxyListActivity.n || i >= proxyListActivity.r) {
                    return -7L;
                }
                return ((coa) proxyListActivity.G.get(i - r2)).hashCode();
            case 15:
                if (((uob) this.d).x == null) {
                    return 0L;
                }
                return ((iy6) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((rsc) ((usc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // fg9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                if (i == v82Var.N0 || i == v82Var.R0 || i == v82Var.S0 || i == v82Var.O0 || i == v82Var.P0 || i == v82Var.Q0 || i == v82Var.T0 || i == v82Var.Y0.b || i == v82Var.Z0.b) {
                    return 10;
                }
                if (i == v82Var.x0 || i == v82Var.E0 || i == v82Var.I0 || i == v82Var.A0) {
                    return 0;
                }
                if (i == v82Var.D0) {
                    return 1;
                }
                if (i == v82Var.H0 || i == v82Var.J0 || i == v82Var.C0 || i == v82Var.W0) {
                    return 2;
                }
                if (i == v82Var.G0 || i == v82Var.U0 || i == v82Var.X0) {
                    return 3;
                }
                if (i == v82Var.y0) {
                    return 4;
                }
                if (i == v82Var.z0) {
                    return 11;
                }
                if (i == v82Var.B0) {
                    return 7;
                }
                if (i == v82Var.K0 || i == v82Var.L0 || i == v82Var.V0) {
                    return 6;
                }
                if (i == v82Var.M0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i2 = dataAutoDownloadActivity.autoDownloadRow;
                if (i == i2) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                i3 = dataAutoDownloadActivity.usageProgressRow;
                if (i == i3) {
                    return 3;
                }
                i4 = dataAutoDownloadActivity.photosRow;
                if (i != i4) {
                    i5 = dataAutoDownloadActivity.videosRow;
                    if (i != i5) {
                        i6 = dataAutoDownloadActivity.filesRow;
                        if (i != i6) {
                            i7 = dataAutoDownloadActivity.storiesRow;
                            if (i != i7) {
                                return 5;
                            }
                        }
                    }
                }
                return 4;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.O || i == dataSettingsActivity.Q || i == dataSettingsActivity.M || i == dataSettingsActivity.R || i == dataSettingsActivity.T) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.N || i == 0 || i == dataSettingsActivity.P || i == dataSettingsActivity.J || i == dataSettingsActivity.S) {
                    return 2;
                }
                if (i == dataSettingsActivity.F || i == dataSettingsActivity.E || i == dataSettingsActivity.G || i == dataSettingsActivity.H || i == dataSettingsActivity.K || i == dataSettingsActivity.L) {
                    return 3;
                }
                if (i == dataSettingsActivity.I) {
                    return 4;
                }
                if (i != dataSettingsActivity.e && i != dataSettingsActivity.h && i != dataSettingsActivity.f) {
                    i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                    if (i != i8) {
                        i9 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i != i9) {
                            i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                            if (i != i10) {
                                return (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) ? 6 : 1;
                            }
                        }
                    }
                }
                return 5;
            case 3:
            case 4:
                return 0;
            case 5:
                return zs8.F(((yo4) ((gp4) obj).F.get(i)).b);
            case 6:
                mo6 mo6Var = (mo6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == mo6Var.c || i == mo6Var.d || i == mo6Var.e || i == mo6Var.f || i == mo6Var.h) {
                    return 1;
                }
                if (i == mo6Var.n) {
                    return 2;
                }
                return i != mo6Var.r ? 4 : 3;
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i == notificationsSettingsActivity.L || i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.T || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.O || i == notificationsSettingsActivity.F || i == notificationsSettingsActivity.y || i == notificationsSettingsActivity.r) {
                    return 0;
                }
                i11 = notificationsSettingsActivity.inappSoundRow;
                if (i != i11) {
                    i12 = notificationsSettingsActivity.inappVibrateRow;
                    if (i != i12 && i != notificationsSettingsActivity.x) {
                        i13 = notificationsSettingsActivity.inappPreviewRow;
                        if (i != i13) {
                            i14 = notificationsSettingsActivity.contactJoinedRow;
                            if (i != i14) {
                                i15 = notificationsSettingsActivity.pinnedMessageRow;
                                if (i != i15 && i != notificationsSettingsActivity.w) {
                                    i16 = notificationsSettingsActivity.badgeNumberMutedRow;
                                    if (i != i16) {
                                        i17 = notificationsSettingsActivity.badgeNumberMessagesRow;
                                        if (i != i17) {
                                            i18 = notificationsSettingsActivity.badgeNumberShowRow;
                                            if (i != i18) {
                                                i19 = notificationsSettingsActivity.inappPriorityRow;
                                                if (i != i19) {
                                                    i20 = notificationsSettingsActivity.inchatSoundRow;
                                                    if (i != i20 && i != notificationsSettingsActivity.Q) {
                                                        i21 = notificationsSettingsActivity.accountsAllRow;
                                                        if (i != i21) {
                                                            i22 = notificationsSettingsActivity.resetNotificationsRow;
                                                            if (i == i22) {
                                                                return 2;
                                                            }
                                                            i23 = notificationsSettingsActivity.privateRow;
                                                            if (i != i23) {
                                                                i24 = notificationsSettingsActivity.groupRow;
                                                                if (i != i24) {
                                                                    i25 = notificationsSettingsActivity.channelsRow;
                                                                    if (i != i25) {
                                                                        i26 = notificationsSettingsActivity.storiesRow;
                                                                        if (i != i26) {
                                                                            i27 = notificationsSettingsActivity.reactionsRow;
                                                                            if (i != i27) {
                                                                                if (i == notificationsSettingsActivity.K || i == notificationsSettingsActivity.E || i == notificationsSettingsActivity.M || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.G || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.U) {
                                                                                    return 4;
                                                                                }
                                                                                return i != notificationsSettingsActivity.s ? 5 : 6;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return 3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return 1;
            case 8:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i28 = passcodeActivity.fingerprintRow;
                if (i != i28 && i != passcodeActivity.O && i != passcodeActivity.L && i != passcodeActivity.K) {
                    i29 = passcodeActivity.changePasscodeRow;
                    if (i != i29) {
                        i30 = passcodeActivity.autoLockRow;
                        if (i != i30) {
                            i31 = passcodeActivity.disablePasscodeRow;
                            if (i != i31) {
                                if (i == passcodeActivity.I || i == passcodeActivity.P || i == passcodeActivity.H || i == passcodeActivity.M) {
                                    return 2;
                                }
                                if (i == passcodeActivity.N || i == passcodeActivity.J) {
                                    return 3;
                                }
                                if (i == 0) {
                                    return 4;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 9:
                return 0;
            case 10:
                oh8 oh8Var = (oh8) obj;
                return (i == oh8Var.E || i == oh8Var.F) ? 1 : 0;
            case 11:
                wh8 wh8Var = (wh8) obj;
                ArrayList arrayList = wh8Var.f;
                if (wh8Var.Z) {
                    return 2;
                }
                if (wh8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i == wh8Var.n.size() ? 4 : 3;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                i32 = proxyListActivity.proxyAddRow;
                if (i == i32 || i == proxyListActivity.E) {
                    return 1;
                }
                i33 = proxyListActivity.useProxyRow;
                if (i == i33 || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i != proxyListActivity.x) {
                    return (i < proxyListActivity.n || i >= proxyListActivity.r) ? 4 : 5;
                }
                return 6;
            case 14:
                return i != 0 ? 0 : 1;
            case 15:
            default:
                return super.d(i);
            case 16:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 17:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06a1  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        ht3 o;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String M02;
        int i22;
        int i23;
        ht3 o2;
        int i24;
        boolean z2;
        boolean z3;
        int i25;
        boolean z4;
        int i26;
        String str;
        CharSequence charSequence;
        int i27;
        int i28;
        String M03;
        int i29;
        CharSequence c;
        int i30;
        boolean a;
        CharSequence charSequence2;
        int i31;
        pub pubVar;
        int i32;
        TextView textView;
        tsc tscVar;
        byte b = this.c;
        Object obj = this.d;
        char c2 = 4;
        Object obj2 = this.e;
        r8 = false;
        r8 = false;
        boolean z5 = false;
        int i33 = 0;
        int i34 = 0;
        r8 = false;
        boolean z6 = false;
        boolean z7 = true;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                v82 v82Var = (v82) obj2;
                boolean z8 = v82Var.q0;
                dnc dncVar = v82Var.Y0;
                dnc dncVar2 = v82Var.Z0;
                rxb rxbVar = v82Var.c;
                boolean z9 = v82Var.J;
                int i35 = bh9Var.f;
                View view = bh9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        oq8 oq8Var = (oq8) view;
                                        oq8Var.setDivider(false);
                                        if (i == v82Var.N0) {
                                            oq8Var.a(fi6.M0(2131746766, null), fi6.M0(2131746765, null), wr5.c, R.drawable.filled_poll_view_24, !v82Var.m0);
                                        } else {
                                            if (i == v82Var.R0) {
                                                oq8Var.a(fi6.M0(2131746791, null), fi6.M0(2131746790, null), wr5.f, R.drawable.filled_poll_multiple_24, v82Var.n0);
                                            } else if (i == v82Var.P0) {
                                                oq8Var.a(fi6.M0(2131746789, null), fi6.M0(2131746788, null), wr5.w, R.drawable.filled_poll_revote_24, v82Var.g0);
                                            } else if (i == v82Var.O0) {
                                                oq8Var.a(fi6.M0(2131746793, null), fi6.M0(2131746792, null), wr5.s, R.drawable.filled_poll_add_24, v82Var.i0);
                                            } else if (i == v82Var.Q0) {
                                                oq8Var.a(fi6.M0(2131746764, null), fi6.M0(2131746763, null), wr5.h, R.drawable.filled_poll_shuffle_24, v82Var.h0);
                                            } else if (i == v82Var.S0) {
                                                oq8Var.a(fi6.M0(2131746768, null), fi6.M0(2131746767, null), wr5.n, R.drawable.filled_poll_correct_24, v82Var.o0);
                                            } else if (i == dncVar2.b) {
                                                oq8Var.a(fi6.M0(2131746779, null), fi6.M0(2131746778, null), wr5.e, R.drawable.filled_location, dncVar2.a);
                                            } else if (i == dncVar.b) {
                                                oq8Var.a(fi6.M0(2131746771, null), fi6.M0(2131746770, null), wr5.d, R.drawable.msg_folders_groups, dncVar.a);
                                            } else if (i == v82Var.T0) {
                                                oq8Var.a(fi6.M0(2131746777, null), fi6.M0(2131746776, null), wr5.r, R.drawable.filled_poll_deadline_24, (v82Var.j0 == 0 && v82Var.k0 == 0) ? false : true);
                                                oq8Var = oq8Var;
                                                oq8Var.setDivider((v82Var.j0 == 0 && v82Var.k0 == 0) ? false : true);
                                            }
                                            oq8Var = oq8Var;
                                        }
                                        if (i == v82Var.S0) {
                                            oq8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == v82Var.O0) {
                                            Switch checkBox = oq8Var.getCheckBox();
                                            if (!v82Var.o0 && !v82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            oq8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                pub pubVar2 = (pub) view;
                                if (i == v82Var.X0) {
                                    String M04 = fi6.M0(2131746787, null);
                                    ArrayList arrayList = v82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        i0 = fi6.M0(2131745451, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? fi6.i0(2131750475, (String) arrayList.get(0)) : fi6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    pubVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == v82Var.U0) {
                                    v82Var.j0(pubVar2, false);
                                    break;
                                } else {
                                    pubVar2.g(-1, vxb.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = vxb.u0(vxb.H6, rxbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(vxb.u0(vxb.e7, rxbVar), mode));
                                    v82Var.A1 = drawable;
                                    v82Var.B1 = drawable2;
                                    pubVar2.p(fi6.M0(z9 ? 2131743624 : 2131754464, null), new lp2(drawable, drawable2), false);
                                    pubVar2.y = 20;
                                    pubVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            fvb fvbVar = (fvb) view;
                            fvbVar.setFixedSize(0);
                            new lp2(new ColorDrawable(vxb.u0(vxb.U6, rxbVar)), vxb.W0(context, R.drawable.greydivider_bottom, vxb.V6)).x = true;
                            if (i == v82Var.C0) {
                                fvbVar.setText(fi6.M0(2131754465, null));
                                break;
                            } else if (i == v82Var.J0) {
                                fvbVar.setFixedSize(12);
                                fvbVar.setText(null);
                                break;
                            } else {
                                int i36 = v82Var.V - v82Var.b0;
                                if (i36 <= 0) {
                                    fvbVar.setText(fi6.M0(z9 ? 2131743664 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    fvbVar.setText(fi6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == v82Var.W0) {
                                    fvbVar.setText(fi6.M0(2131746780, null));
                                    break;
                                } else {
                                    fvbVar.setText(fi6.a0(null, null, 2131754463, fi6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        tub tubVar = (tub) view;
                        if (i == v82Var.K0) {
                            tubVar.f(fi6.M0(2131743649, null), v82Var.r0, v82Var.L0 != -1);
                            tubVar.e(null, true);
                            break;
                        } else if (i == v82Var.L0) {
                            tubVar.f(fi6.M0(2131743648, null), v82Var.s0, false);
                            tubVar.e(null, true);
                            break;
                        } else if (i == v82Var.V0) {
                            tubVar.f(fi6.M0(2131746781, null), v82Var.l0, false);
                            tubVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    tl5 tl5Var = (tl5) view;
                    if (i == v82Var.x0) {
                        tl5Var.getTextView().setGravity(19);
                        tl5Var.setText(fi6.M0(z9 ? 2131743610 : 2131746807, null));
                        break;
                    } else if (i == v82Var.A0) {
                        tl5Var.getTextView().setGravity(19);
                        tl5Var.setText(fi6.M0(2131754466, null));
                        break;
                    } else {
                        tl5Var.getTextView().setGravity((fi6.a0 ? 5 : 3) | 16);
                        if (i == v82Var.E0) {
                            if (z8) {
                                tl5Var.setText(fi6.M0(2131746089, null));
                                break;
                            } else {
                                tl5Var.setText(fi6.M0(z9 ? 2131743628 : 2131754231, null));
                                break;
                            }
                        } else if (i == v82Var.I0) {
                            tl5Var.setText(fi6.M0(2131745129, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                ht3 ht3Var = dataAutoDownloadActivity.H;
                int i38 = bh9Var.f;
                View view2 = bh9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    fvb fvbVar2 = (fvb) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        fvbVar2.setText(fi6.M0(2131753829, null));
                                        fvbVar2.setFixedSize(0);
                                        fvbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                fvbVar2.setText(fi6.M0(2131753809, null));
                                            } else if (i37 == 1) {
                                                fvbVar2.setText(fi6.M0(2131753804, null));
                                            } else if (i37 == 2) {
                                                fvbVar2.setText(fi6.M0(2131753807, null));
                                            }
                                            fvbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            fvbVar2.setText(null);
                                            fvbVar2.setFixedSize(12);
                                            fvbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                zw7 zw7Var = (zw7) view2;
                                zw7Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = fi6.M0(2131753803, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = fi6.M0(2131753792, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = fi6.M0(2131753795, null);
                                            zw7Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = fi6.M0(2131753824, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = it3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = it3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = it3.q(i7).o();
                                }
                                long j = o.b[it3.x(i6)];
                                StringBuilder sb = new StringBuilder();
                                i9 = dataAutoDownloadActivity.storiesRow;
                                if (i != i9) {
                                    i10 = 0;
                                    int i39 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i39 < iArr.length) {
                                            if ((iArr[i39] & i6) != 0) {
                                                if (sb.length() != 0) {
                                                    sb.append(", ");
                                                }
                                                if (i39 == 0) {
                                                    sb.append(fi6.M0(2131753827, null));
                                                } else if (i39 == 1) {
                                                    sb.append(fi6.M0(2131753800, null));
                                                } else if (i39 == 2) {
                                                    sb.append(fi6.M0(2131753821, null));
                                                } else if (i39 == 3) {
                                                    sb.append(fi6.M0(2131753828, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(fi6.M0(2131753812, null));
                                            } else {
                                                sb.append(fi6.a0("AutoDownloadUpToOnAllChats", null, 2131753793, bm.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(fi6.M0(2131753814, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(fi6.a0("AutoDownloadOnFor", null, 2131753811, sb.toString())) : new StringBuilder(fi6.a0("AutoDownloadOnUpToFor", null, 2131753806, bm.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(fi6.a0("AutoDownloadOn", null, 2131753813, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(fi6.a0("AutoDownloadOff", null, 2131753814, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    zw7Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                zw7Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.s0((mwa) view2);
                            break;
                        }
                    } else {
                        tl5 tl5Var2 = (tl5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            tl5Var2.setText(fi6.M0(2131753825, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            tl5Var2.setText(fi6.M0(2131753794, null));
                            break;
                        }
                    }
                } else {
                    tub tubVar2 = (tub) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        tubVar2.setDrawCheckRipple(true);
                        tubVar2.f(fi6.M0(2131753816, null), ht3Var.g, false);
                        tubVar2.setTag(Integer.valueOf(ht3Var.g ? vxb.Z5 : vxb.Y5));
                        xyb.h(ht3Var.g ? vxb.Z5 : vxb.Y5, null, tubVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = bh9Var.f;
                View view3 = bh9Var.a;
                switch (i40) {
                    case 1:
                        nwb nwbVar = (nwb) view3;
                        nwbVar.setCanDisable(false);
                        xyb.X(nwbVar.getTextView(), vxb.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            nwbVar.setIcon(0);
                            int i41 = ij7.e1().getInt("VoipDataSaving", zuc.c());
                            nwbVar.c(fi6.M0(2131742783, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : fi6.M0(2131743351, null) : fi6.M0(2131743354, null) : fi6.M0(2131743352, null) : fi6.M0(2131743353, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                nwbVar.setIcon(0);
                                nwbVar.b(fi6.M0(2131746243, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    nwbVar.setIcon(0);
                                    nwbVar.setCanDisable(true);
                                    xyb.X(nwbVar.getTextView(), vxb.j7, null);
                                    nwbVar.b(fi6.M0(2131745750, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        nwbVar.setIcon(0);
                                        nwbVar.b(fi6.M0(2131746485, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        tl5 tl5Var3 = (tl5) view3;
                        if (i == dataSettingsActivity.d) {
                            tl5Var3.setText(fi6.M0(2131753753, null));
                            break;
                        } else if (i == 0) {
                            tl5Var3.setText(fi6.M0(2131751635, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            tl5Var3.setText(fi6.M0(2131752571, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            tl5Var3.setText(fi6.M0(2131746253, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            tl5Var3.setText(fi6.M0(2131743994, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            tl5Var3.setText(fi6.M0(2131753750, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            tl5Var3.setText(fi6.M0(2131745558, null));
                            break;
                        }
                        break;
                    case 3:
                        tub tubVar3 = (tub) view3;
                        if (i == dataSettingsActivity.E) {
                            tubVar3.f(fi6.M0(2131751103, null), doa.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                tubVar3.f("(beta only) Show MKV as Video", doa.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                tubVar3.f("(beta only) Stream All Videos", doa.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = fi6.M0(2131753751, null);
                                boolean z11 = doa.a;
                                tubVar3.f(M05, we6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = fi6.M0(2131753749, null);
                                boolean z12 = doa.a;
                                tubVar3.f(M06, we6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        fvb fvbVar3 = (fvb) view3;
                        if (i == dataSettingsActivity.I) {
                            fvbVar3.setText(fi6.M0(2131751117, null));
                            break;
                        }
                        break;
                    case 5:
                        zw7 zw7Var2 = (zw7) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = fi6.M0(2131745559, null);
                            e2a e2aVar = f9f.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = e2aVar.c(i31);
                            a = f9f.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = fi6.M0(2131745566, null);
                                e2a e2aVar2 = f9f.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = e2aVar2.c(i30);
                                a = f9f.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = fi6.M0(2131745568, null);
                                    e2a e2aVar3 = f9f.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = e2aVar3.c(i29);
                                    z3 = f9f.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i42 = 0;
                                        boolean z13 = false;
                                        int i43 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            char c3 = c2;
                                            boolean z16 = z13;
                                            if (i42 < iArr2.length) {
                                                if (!z13) {
                                                    z16 = z13;
                                                    if ((iArr2[i42] & 1) != 0) {
                                                        i43++;
                                                        z16 = true;
                                                    }
                                                }
                                                if (!z14 && (iArr2[i42] & 4) != 0) {
                                                    i43++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i42] & 8) != 0) {
                                                    i43++;
                                                    z15 = true;
                                                }
                                                i42++;
                                                c2 = c3;
                                                z13 = z16;
                                                z14 = z14;
                                                z15 = z15;
                                            } else {
                                                if (!o2.g || i43 == 0) {
                                                    sb2.append(fi6.M0(2131747843, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(fi6.M0(2131753802, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(fi6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(fi6.M0(2131753823, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[it3.x(8)], true, false)));
                                                    }
                                                }
                                                if ((z13 || z14 || z15) && z3) {
                                                    z6 = true;
                                                }
                                                z3 = z6;
                                                charSequence2 = sb2;
                                            }
                                        }
                                    } else {
                                        charSequence2 = charSequence;
                                    }
                                    zw7Var2.setAnimationsEnabled(true);
                                    zw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = fi6.M0(2131742341, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = it3.q(i27).N.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = it3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = fi6.M0(2131742343, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = it3.q(i25).O.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = it3.q(i26).p();
                                    } else {
                                        M02 = fi6.M0(2131742342, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = it3.q(i22).P.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = it3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        zw7Var2.setAnimationsEnabled(true);
                                        zw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    zw7Var2.setAnimationsEnabled(true);
                                    zw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                }
                            }
                        }
                        z3 = a;
                        z2 = true;
                        str = M03;
                        charSequence = c;
                        o2 = null;
                        if (o2 == null) {
                        }
                        zw7Var2.setAnimationsEnabled(true);
                        zw7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        pub pubVar3 = (pub) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                pubVar3.r(fi6.M0(2131744376, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pubVar = pubVar3;
                                pubVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                pubVar = pubVar3;
                                String M07 = fi6.M0(2131744376, null);
                                long j2 = dataSettingsActivity.Y;
                                pubVar.r(M07, j2 <= 0 ? "" : bm.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pubVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            pubVar = pubVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                tbb c4 = tbb.c(i32);
                                pubVar.r(fi6.M0(2131748009, null), bm.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(doa.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(doa.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    pubVar.r(fi6.M0(2131744380, null), fi6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748909 : 2131745480, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                pubVar = pubVar;
                            }
                        }
                        pubVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                bk4 bk4Var = (bk4) bh9Var.a;
                int id = bk4Var.b != null ? bk4Var.getId() : -1;
                zj4 zj4Var = (zj4) ((dk4) obj2).h.get(i);
                bk4Var.b = zj4Var;
                bk4Var.e = i;
                bk4Var.setContentDescription(zj4Var.b);
                bk4Var.requestLayout();
                boolean z18 = bk4Var.n;
                zj4 zj4Var2 = bk4Var.b;
                if (z18 != (zj4Var2 != null && zj4Var2.g)) {
                    bn.release(bk4Var, bk4Var.r);
                    bn.release(bk4Var, bk4Var.P);
                    bn.release(bk4Var, bk4Var.R);
                    bn.release(bk4Var, bk4Var.T);
                    if (bk4Var.m0) {
                        bk4Var.r = bn.update(bk4Var.b.g ? 26 : 0, bk4Var, bk4Var.r, bk4Var.s);
                        bk4Var.P = bn.update(bk4Var.b.g ? 26 : 0, bk4Var, bk4Var.P, bk4Var.Q);
                        bk4Var.R = bn.update(bk4Var.b.g ? 26 : 0, bk4Var, bk4Var.R, bk4Var.S);
                        bk4Var.T = bn.update(bk4Var.b.g ? 26 : 0, bk4Var, bk4Var.T, bk4Var.U);
                    }
                    bk4Var.n = bk4Var.b.g;
                }
                if (id != bk4Var.getId()) {
                    bk4Var.l0 = bk4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                py0 py0Var = (py0) bh9Var.a;
                yk4 yk4Var = (yk4) obj2;
                ArrayList arrayList2 = yk4Var.r1;
                ArrayList arrayList3 = yk4Var.q1;
                if (i < arrayList3.size()) {
                    xyb.s(py0Var.getImageView(), vxb.D5, null, PorterDuff.Mode.MULTIPLY);
                    ni7 ni7Var = (ni7) arrayList3.get(i);
                    xyb.X(py0Var.getTextView(), vxb.d5, null);
                    int i44 = ni7Var.g;
                    int i45 = ij7.x5;
                    int i46 = i44 & 31;
                    py0Var.a(xa7.E5(oy3.m(ni7Var.b, py0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ni7Var.c, py0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new lr4(yk4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, ni7Var.m), false);
                    py0Var.getTextView().setEmojiColor(vxb.u0(vxb.xi, yk4Var.H0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!ni7Var.a(k5.a(yk4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    py0Var.setChecked(z7);
                    break;
                } else {
                    py0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = py0Var.getImageView();
                    int i48 = vxb.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    xyb.x(imageView, drawable3, i48, null, mode2);
                    xyb.x(py0Var.getImageView(), drawable4, vxb.e7, null, mode2);
                    lp2 lp2Var = new lp2(drawable3, drawable4);
                    xyb.X(py0Var.getTextView(), vxb.k6, null);
                    py0Var.a(fi6.M0(2131751675, null), 0, lp2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = bh9Var.a;
                yo4 yo4Var = (yo4) ((gp4) obj2).F.get(i);
                int i49 = yo4Var.b;
                so soVar = yo4Var.f;
                String str2 = yo4Var.a;
                int F = zs8.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            fp4 fp4Var = (fp4) view4;
                            fp4Var.f = str2.toString();
                            fp4Var.d = ((Float) soVar.get(null)).floatValue();
                            fp4Var.b = yo4Var.d;
                            fp4Var.c = yo4Var.e;
                            fp4Var.e = soVar;
                            fp4Var.invalidate();
                            break;
                        }
                    } else {
                        tl5 tl5Var4 = (tl5) view4;
                        tl5Var4.setTextColor(vxb.v0(null, vxb.F6, false));
                        tl5Var4.setText(str2);
                        break;
                    }
                } else {
                    md mdVar = (md) view4;
                    mdVar.setTextColor(vxb.v0(null, vxb.d5, false));
                    mdVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                mo6 mo6Var = (mo6) obj2;
                int i50 = bh9Var.f;
                View view5 = bh9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                fvb fvbVar4 = (fvb) view5;
                                if (i == mo6Var.s) {
                                    fvbVar4.setText(fi6.M0(2131748460, null));
                                    break;
                                }
                            }
                        } else {
                            nwb nwbVar2 = (nwb) view5;
                            if (i == mo6Var.r) {
                                xyb.X(nwbVar2.getTextView(), vxb.j7, null);
                                nwbVar2.b(fi6.M0(2131748459, null), false);
                                break;
                            }
                        }
                    } else {
                        avb avbVar = (avb) view5;
                        if (i == mo6Var.c) {
                            avbVar.b(R.drawable.msg_contact_add, fi6.M0(2131754461, null), fi6.M0(2131754460, null), true);
                            break;
                        } else if (i == mo6Var.d) {
                            avbVar.b(R.drawable.msg_permissions, fi6.M0(2131745155, null), fi6.M0(2131745154, null), true);
                            break;
                        } else if (i == mo6Var.e) {
                            avbVar.b(R.drawable.msg_clearcache, fi6.M0(2131752057, null), fi6.M0(2131752053, null), true);
                            break;
                        } else if (i == mo6Var.f) {
                            avbVar.b(R.drawable.msg_newphone, fi6.M0(2131752512, null), fi6.M0(2131752511, null), true);
                            break;
                        } else if (i == mo6Var.h) {
                            avbVar.b(R.drawable.msg_help, fi6.M0(2131751742, null), fi6.M0(2131751741, null), false);
                            break;
                        }
                    }
                } else {
                    tl5 tl5Var5 = (tl5) view5;
                    if (i == 0) {
                        tl5Var5.setText(fi6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 7:
                G(bh9Var, i);
                break;
            case 8:
                H(bh9Var, i);
                break;
            case 9:
                zh8 zh8Var = (zh8) bh9Var.a;
                jg8 jg8Var = (jg8) obj2;
                zh8Var.setAlbumsCount(jg8Var.n);
                while (true) {
                    byte b2 = jg8Var.n;
                    if (i33 >= b2) {
                        zh8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < jg8Var.d.size()) {
                            zh8Var.a(i33, (gu6) jg8Var.d.get(i51));
                        } else {
                            zh8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(bh9Var, i);
                break;
            case 11:
                J(bh9Var, i);
                break;
            case 12:
                K(bh9Var, i);
                break;
            case 13:
                L(bh9Var, i);
                break;
            case 14:
                kta ktaVar = (kta) obj2;
                int i52 = bh9Var.f;
                if (i52 == 0) {
                    ((hta) bh9Var.a).setDialog(kta.y0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = ktaVar.k1) != null) {
                    textView.setText(fi6.a0("SharingLiveLocationTitle", null, 2131745026, fi6.G(zj6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(bh9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (bh9Var.f == 0) {
                    ji3 ji3Var = (ji3) bh9Var.a;
                    ji3Var.s2 = i != arrayList4.size() - 1;
                    ji3Var.setDialog((ei3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                ssc sscVar = (ssc) bh9Var.a;
                usc uscVar = (usc) obj2;
                rsc rscVar = (rsc) uscVar.h.get(i);
                sscVar.a = rscVar;
                sscVar.setContentDescription(rscVar.b);
                sscVar.setAlpha(1.0f);
                sscVar.requestLayout();
                if (uscVar.n0 && (tscVar = uscVar.E) != null && tscVar.s(i)) {
                    z5 = true;
                }
                sscVar.setReordering(z5);
                break;
        }
    }

    @Override // fg9
    public final void w(bh9 bh9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = bh9Var.f;
                View view = bh9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    j69 j69Var = (j69) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != j69Var.h) {
                        j69Var.h = contains;
                        j69Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        j69Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (bh9Var.f != 3 || !list.contains(0)) {
                    t(bh9Var, i);
                    break;
                } else {
                    tub tubVar = (tub) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            tubVar.setChecked(doa.W0);
                            break;
                        }
                    } else {
                        tubVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(bh9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [o82] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View tl5Var;
        View view;
        FrameLayout frameLayout;
        View view2;
        View tl5Var2;
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        rxb rxbVar4;
        rxb rxbVar5;
        View tubVar;
        yg8 yg8Var;
        ViewGroup viewGroup2;
        View wlaVar;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 3;
        Object obj = this.e;
        final byte b5 = 2;
        final byte b6 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                v82 v82Var = (v82) obj;
                boolean z = v82Var.J;
                rxb rxbVar6 = v82Var.c;
                switch (i) {
                    case 0:
                        tl5Var = new tl5((Context) obj2, vxb.F6, 21, 15, false, v82Var.c);
                        break;
                    case 1:
                        View wlaVar2 = new wla(context, (ms9) null);
                        new lp2(new ColorDrawable(vxb.u0(vxb.U6, rxbVar6)), vxb.W0(context, R.drawable.greydivider, vxb.V6)).x = true;
                        tl5Var = wlaVar2;
                        break;
                    case 2:
                        tl5Var = new fvb(context, rxbVar6);
                        break;
                    case 3:
                        tl5Var = new pub(context, rxbVar6);
                        break;
                    case 4:
                    case 11:
                        p82 p82Var = new p82(this, (Context) obj2, v82Var.U ? 1 : 0, v82Var.c, i);
                        if (i == 11 && !z) {
                            p82Var.setTextRight(98);
                            pp8 b7 = p82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b7.setOnClickListener(new View.OnClickListener(this) { // from class: o82
                                public final /* synthetic */ t82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b8 = z2;
                                    t82 t82Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((v82) t82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((v82) t82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((v82) t82Var.e).m0(view3, (qq8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        p82Var.e();
                        p82Var.setIconsColor(vxb.i7);
                        p82Var.c(new q82(this, p82Var, i));
                        tl5Var = p82Var;
                        break;
                    case 5:
                    default:
                        s82 s82Var = new s82(this, (Context) obj2, v82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: o82
                            public final /* synthetic */ t82 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b8 = b5;
                                t82 t82Var = this.b;
                                switch (b8) {
                                    case 0:
                                        ((v82) t82Var.e).t0(-2);
                                        break;
                                    case 1:
                                        ((v82) t82Var.e).t0(-3);
                                        break;
                                    default:
                                        ((v82) t82Var.e).m0(view3, (qq8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, v82Var.c);
                        if (!z) {
                            s82Var.setTextRight(ov7.V1);
                            s82Var.b().setOnClickListener(new fd1((Object) this, (Object) s82Var, (byte) 12));
                        }
                        int i2 = vxb.i7;
                        s82Var.setIconsColor(i2);
                        yi2 yi2Var = s82Var.r;
                        if (yi2Var != null) {
                            yi2Var.getCheckBoxBase().i(bm.M(6.0f));
                            CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                            float f = s82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        s82Var.getCheckBox().b(-1, i2, vxb.e7);
                        s82Var.c(new b00(this, s82Var, b5));
                        s82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = s82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, s82Var, b5));
                        textView.setOnKeyListener(new y6(s82Var, b5));
                        tl5Var = s82Var;
                        break;
                    case 6:
                        tl5Var = new tub(context, rxbVar6);
                        break;
                    case 7:
                        r82 r82Var = new r82(this, context, v82Var.U ? 1 : 0);
                        r82Var.e();
                        if (!z) {
                            r82Var.setTextRight(98);
                            r82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: o82
                                public final /* synthetic */ t82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b8 = b6;
                                    t82 t82Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((v82) t82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((v82) t82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((v82) t82Var.e).m0(view3, (qq8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        r82Var.setIconsColor(vxb.i7);
                        r82Var.c(new b00(this, r82Var, b6));
                        tl5Var = r82Var;
                        break;
                    case 8:
                        View n82Var = new n82(context, false ? 1 : 0);
                        n82Var.setTag(-33024);
                        tl5Var = n82Var;
                        break;
                    case 9:
                        View wbVar = new wb(b2, context, this);
                        wbVar.setTag(-33024);
                        tl5Var = wbVar;
                        break;
                    case 10:
                        oq8 oq8Var = new oq8(context, rxbVar6);
                        oq8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        tl5Var = oq8Var;
                        break;
                }
                return a37.h(tl5Var, tl5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    tub tubVar2 = new tub(context2);
                    tubVar2.d(vxb.a6, vxb.I6, vxb.J6, vxb.K6, vxb.L6);
                    tubVar2.setTypeface(bm.o());
                    tubVar2.setHeight(56);
                    view = tubVar2;
                } else if (i == 1) {
                    view = new wla(context2, (ms9) null);
                } else if (i == 2) {
                    view = new tl5(context2);
                } else if (i != 3) {
                    view = i != 4 ? new fvb(context2) : new zw7(context2);
                } else {
                    mwa mwaVar = new mwa(context2, null);
                    mwaVar.setCallback(new ow2(this, (byte) 13));
                    view = mwaVar;
                }
                return a37.h(view, view, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View pubVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new pub(context3) : new zw7(context3) : new fvb(context3) : new tub(context3) : new tl5(context3, 22) : new nwb(context3) : new wla(context3, (ms9) null);
                return a37.h(pubVar, pubVar, -1, -2);
            case 3:
                return new kf9(new bk4((dk4) obj, (Context) obj2));
            case 4:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new ng9(-1, -2));
                return new kf9(py0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = zs8.F(zs8.G(3)[i]);
                if (F == 1) {
                    frameLayout = new tl5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new md(launchActivity, null);
                } else {
                    fp4 fp4Var = new fp4(launchActivity);
                    fp4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    fp4Var.h = textPaint;
                    textPaint.setTextSize(bm.M(16.0f));
                    p7a p7aVar = new p7a(launchActivity);
                    fp4Var.a = p7aVar;
                    p7aVar.setReportChanges(true);
                    p7aVar.setDelegate(new vl4(fp4Var, b6));
                    p7aVar.setImportantForAccessibility(2);
                    fp4Var.addView(p7aVar, x2f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = fp4Var;
                }
                frameLayout.setLayoutParams(new ng9(-1, -2));
                return new kf9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View tl5Var3 = new tl5(context4);
                    xyb.h(vxb.X5, null, tl5Var3);
                    view2 = tl5Var3;
                } else if (i == 1) {
                    avb avbVar = new avb(context4);
                    avbVar.setMultilineDetail(true);
                    xyb.h(vxb.X5, null, avbVar);
                    view2 = avbVar;
                } else if (i == 2) {
                    view2 = new wla(context4, (ms9) null);
                } else if (i != 3) {
                    view2 = new fvb(context4);
                } else {
                    View nwbVar = new nwb(context4);
                    xyb.h(vxb.X5, null, nwbVar);
                    view2 = nwbVar;
                }
                return a37.h(view2, view2, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    rxbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    tl5Var2 = new tl5(context5, rxbVar);
                } else if (i == 1) {
                    rxbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    tl5Var2 = new tub(context5, rxbVar2);
                } else if (i == 2) {
                    tl5Var2 = new avb(context5);
                } else if (i == 3) {
                    rxbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    tl5Var2 = new zw7((Context) obj2, 21, 64, true, rxbVar3);
                } else if (i == 4) {
                    tl5Var2 = new wla(context5, (ms9) null);
                } else if (i != 5) {
                    rxbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    tl5Var2 = new fvb(context5, rxbVar5);
                } else {
                    rxbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    tl5Var2 = new nwb(0, rxbVar4, context5);
                }
                return new kf9(tl5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    tubVar = new tub(context6);
                } else if (i == 1) {
                    tubVar = new nwb(context6);
                } else if (i == 3) {
                    tubVar = new tl5(context6);
                } else if (i != 4) {
                    tubVar = new fvb(context6);
                } else {
                    tubVar = new d78(context6);
                    tubVar.setTag(-33024);
                }
                return new kf9(tubVar);
            case 9:
                Context context7 = (Context) obj2;
                zh8 zh8Var = new zh8(context7);
                zh8Var.e = new Paint();
                zh8Var.b = new gu6[4];
                zh8Var.a = new xh8[4];
                for (int i3 = 0; i3 < 4; i3++) {
                    zh8Var.a[i3] = new xh8(zh8Var, context7);
                    zh8Var.addView(zh8Var.a[i3]);
                    zh8Var.a[i3].setVisibility(4);
                    zh8Var.a[i3].setTag(Integer.valueOf(i3));
                    zh8Var.a[i3].setOnClickListener(new zb7(zh8Var, (byte) 18));
                }
                zh8Var.setDelegate(new u78(this, b4));
                return new kf9(zh8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    rxb rxbVar7 = ((oh8) obj).J0;
                    zg8 zg8Var = new zg8(context8);
                    zg8Var.e = new dd7(zg8Var, r10);
                    TextView textView2 = new TextView(context8);
                    zg8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    zg8Var.addView(textView2, x2f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    zg8Var.b = textView3;
                    xyb.X(textView3, vxb.ig, rxbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    zg8Var.addView(textView3, x2f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    bh8 bh8Var = new bh8(context8);
                    Paint paint = new Paint();
                    bh8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    bh8Var.b = paint2;
                    bh8Var.c = bm.M(16.0f);
                    bh8Var.d = 0;
                    bh8Var.e = 0.0f;
                    bh8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    zg8Var.c = bh8Var;
                    zg8Var.addView(bh8Var, x2f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    zg8Var.setSeekBarDelegate(new u78(this, b3));
                    yg8Var = zg8Var;
                } else {
                    yg8 yg8Var2 = new yg8(context8);
                    yg8Var2.setOnClickListener(new zb7(this, (byte) 16));
                    yg8Var = yg8Var2;
                }
                return new kf9(yg8Var);
            case 11:
                wh8 wh8Var = (wh8) obj;
                boolean z3 = wh8Var.s0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    qg8 qg8Var = new qg8(context9, null);
                    qg8Var.setDelegate(new th8(this));
                    qg8Var.getCheckFrame().setVisibility(wh8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = qg8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new ng9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, x2f.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new foa(1, null, context9);
                } else if (i != 3) {
                    es3 es3Var = new es3(context9, null);
                    es3Var.setForceDarkTheme(z3);
                    viewGroup2 = es3Var;
                } else {
                    pub pubVar2 = new pub(23, context9, true);
                    pubVar2.setLayoutParams(new ng9(-1, -2));
                    viewGroup2 = pubVar2;
                    if (z3) {
                        xyb.W(pubVar2.a, wh8Var.w0, null);
                        xyb.s(pubVar2.e, vxb.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = pubVar2;
                    }
                }
                return new kf9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                bi8 bi8Var = new bi8(context10);
                bi8Var.setWillNotDraw(false);
                mf0 mf0Var = new mf0(context10);
                bi8Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(4.0f));
                bi8Var.addView(mf0Var, x2f.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                bi8Var.b = frameLayout4;
                bi8Var.addView(frameLayout4, x2f.e(42, 42, 53));
                ai8 ai8Var = new ai8(context10);
                bi8Var.e = ai8Var;
                ai8Var.setWillNotDraw(false);
                ai8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                bi8Var.addView(ai8Var, x2f.e(-1, 16, 83));
                ai8Var.addView(go4.k(context10, R.drawable.ic_video), x2f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                bi8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                ai8Var.addView(textView4, x2f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yi2 yi2Var2 = new yi2(24, null, context10);
                bi8Var.c = yi2Var2;
                yi2Var2.setDrawBackgroundAsArc(11);
                yi2Var2.b(vxb.Q9, vxb.R9, vxb.P9);
                bi8Var.addView(yi2Var2, x2f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yi2Var2.setVisibility(0);
                bi8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new zb7(this, (byte) 20));
                return new kf9(bi8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    wlaVar = new wla(context11, (ms9) null);
                } else if (i == 1) {
                    wlaVar = new nwb(context11);
                    xyb.h(vxb.X5, null, wlaVar);
                } else if (i == 2) {
                    wlaVar = new tl5(context11);
                    xyb.h(vxb.X5, null, wlaVar);
                } else if (i == 3) {
                    wlaVar = new tub(context11);
                    xyb.h(vxb.X5, null, wlaVar);
                } else if (i == 4) {
                    wlaVar = new fvb(context11);
                } else if (i != 6) {
                    wlaVar = new j69((ProxyListActivity) obj, context11);
                    xyb.h(vxb.X5, null, wlaVar);
                } else {
                    wlaVar = new mwa(context11, null);
                    xyb.h(vxb.X5, null, wlaVar);
                }
                return a37.h(wlaVar, wlaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                kta ktaVar = (kta) obj;
                if (i != 0) {
                    FrameLayout e09Var = new e09(context12, r10);
                    e09Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    ktaVar.k1 = textView5;
                    xyb.X(textView5, vxb.D5, ktaVar.H0);
                    ktaVar.k1.setTextSize(1, 14.0f);
                    ktaVar.k1.setGravity(17);
                    ktaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    e09Var.addView(ktaVar.k1, x2f.c(40.0f, -1));
                    frameLayout2 = e09Var;
                } else {
                    frameLayout2 = new hta(54, ktaVar.H0, context12, false);
                }
                return new kf9(frameLayout2);
            case 15:
                return new kf9(new tob((uob) obj, ((uob) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View ji3Var = i == 0 ? new ji3(context13, false) : new kh6(context13);
                ji3Var.setLayoutParams(new ng9(-1, -2));
                return new kf9(ji3Var);
            default:
                return new kf9(new ssc((usc) obj, (Context) obj2));
        }
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                zp8 zp8Var = v82Var.z1;
                boolean z = v82Var.J;
                int i2 = bh9Var.f;
                View view = bh9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                qq8 qq8Var = (qq8) view;
                                qq8Var.setTag(1);
                                CharSequence charSequence = v82Var.e0;
                                qq8Var.o(charSequence != null ? charSequence : "", fi6.M0(2131754467, null), false);
                                qq8Var.setTag(null);
                                if (!z) {
                                    qq8Var.e.a(zp8Var.b(-3), false);
                                }
                                v82Var.x0(bh9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = bh9Var.b();
                            qq8 qq8Var2 = (qq8) view;
                            qq8Var2.setTag(1);
                            qq8Var2.a.a(v82Var.n0, false);
                            int i3 = b2 - v82Var.F0;
                            qq8Var2.o(v82Var.W[i3], fi6.M0(z ? 2131743611 : 2131747416, null), true);
                            qq8Var2.setTag(null);
                            if (v82Var.w0 == b2) {
                                EditTextBoldCursor textView = qq8Var2.getTextView();
                                textView.requestFocus();
                                v82Var.d.v(textView);
                                v82Var.w0 = -1;
                            }
                            if (!z) {
                                qq8Var2.e.a(zp8Var.b(i3), false);
                            }
                            v82Var.x0(b2, view);
                            break;
                        }
                    } else {
                        qq8 qq8Var3 = (qq8) view;
                        qq8Var3.setTag(1);
                        CharSequence charSequence2 = v82Var.d0;
                        qq8Var3.o(charSequence2 != null ? charSequence2 : "", fi6.M0(2131746091, null), false);
                        qq8Var3.setTag(null);
                        qq8Var3.e.a(zp8Var.b(-2), false);
                        v82Var.x0(bh9Var.b(), view);
                        break;
                    }
                } else {
                    qq8 qq8Var4 = (qq8) view;
                    qq8Var4.setTag(1);
                    CharSequence charSequence3 = v82Var.c0;
                    qq8Var4.o(charSequence3 != null ? charSequence3 : "", fi6.M0(z ? 2131743609 : 2131746090, null), true);
                    qq8Var4.setTag(null);
                    v82Var.x0(bh9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (bh9Var.f == 3) {
                    tub tubVar = (tub) bh9Var.a;
                    int b3 = bh9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = doa.a;
                                            tubVar.setChecked(we6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = doa.a;
                                        tubVar.setChecked(we6.e(2048));
                                        break;
                                    }
                                } else {
                                    tubVar.setChecked(doa.y0);
                                    break;
                                }
                            } else {
                                tubVar.setChecked(doa.x0);
                                break;
                            }
                        } else {
                            tubVar.setChecked(doa.w0);
                            break;
                        }
                    } else {
                        tubVar.setChecked(doa.z0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (bh9Var.f == 3) {
                    tub tubVar2 = (tub) bh9Var.a;
                    int b4 = bh9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            tubVar2.setChecked(doa.W0);
                            break;
                        }
                    } else {
                        tubVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // fg9
    public final void z(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                v82 v82Var = (v82) this.e;
                int i = bh9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((qq8) bh9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (v82Var.U) {
                            m82 m82Var = v82Var.O;
                            if (m82Var != null) {
                                m82Var.f();
                            }
                            v82Var.o0(true);
                        }
                        v82Var.s1 = null;
                        textView.clearFocus();
                        v82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public t82(gp4 gp4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = gp4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ t82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public t82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}

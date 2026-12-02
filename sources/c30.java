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
import org.telegram.messenger.MediaController;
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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class c30 extends tb9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public c30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        og3 og3Var = new og3();
        og3Var.a = ue6.M0(2131743811, null);
        og3Var.b = ue6.M0(2131743803, null);
        og3Var.c = (byte) 0;
        og3Var.d = (byte) 0;
        og3Var.e = true;
        og3Var.f = false;
        og3Var.g = (byte) 0;
        og3Var.h = currentTimeMillis;
        og3Var.i = false;
        og3Var.j = false;
        og3Var.k = 2;
        arrayList.add(og3Var);
        og3 og3Var2 = new og3();
        og3Var2.a = ue6.M0(2131743810, null);
        og3Var2.b = ue6.M0(2131743802, null);
        og3Var2.c = (byte) 1;
        og3Var2.d = (byte) 2;
        og3Var2.e = false;
        og3Var2.f = false;
        og3Var2.g = (byte) 0;
        og3Var2.h = currentTimeMillis - 3600;
        og3Var2.i = false;
        og3Var2.j = false;
        og3Var2.k = -1;
        arrayList.add(og3Var2);
        og3 og3Var3 = new og3();
        og3Var3.a = ue6.M0(2131743809, null);
        og3Var3.b = ue6.M0(2131743801, null);
        og3Var3.c = (byte) 2;
        og3Var3.d = (byte) 3;
        og3Var3.e = false;
        og3Var3.f = true;
        og3Var3.g = (byte) 0;
        og3Var3.h = currentTimeMillis - 7200;
        og3Var3.i = false;
        og3Var3.j = true;
        og3Var3.k = -1;
        arrayList.add(og3Var3);
        og3 og3Var4 = new og3();
        og3Var4.a = ue6.M0(2131743808, null);
        og3Var4.b = ue6.M0(2131743800, null);
        og3Var4.c = (byte) 3;
        og3Var4.d = (byte) 0;
        og3Var4.e = false;
        og3Var4.f = false;
        og3Var4.g = (byte) 2;
        og3Var4.h = currentTimeMillis - 10800;
        og3Var4.i = false;
        og3Var4.j = false;
        og3Var4.k = -1;
        arrayList.add(og3Var4);
        og3 og3Var5 = new og3();
        og3Var5.a = ue6.M0(2131743807, null);
        og3Var5.b = ue6.M0(2131743799, null);
        og3Var5.c = (byte) 4;
        og3Var5.d = (byte) 0;
        og3Var5.e = false;
        og3Var5.f = false;
        og3Var5.g = (byte) 1;
        og3Var5.h = currentTimeMillis - 14400;
        og3Var5.i = false;
        og3Var5.j = false;
        og3Var5.k = 2;
        arrayList.add(og3Var5);
        og3 og3Var6 = new og3();
        og3Var6.a = ue6.M0(2131743806, null);
        og3Var6.b = ue6.M0(2131743798, null);
        og3Var6.c = (byte) 5;
        og3Var6.d = (byte) 0;
        og3Var6.e = false;
        og3Var6.f = false;
        og3Var6.g = (byte) 0;
        og3Var6.h = currentTimeMillis - 18000;
        og3Var6.i = false;
        og3Var6.j = false;
        og3Var6.k = -1;
        arrayList.add(og3Var6);
        og3 og3Var7 = new og3();
        og3Var7.a = ue6.M0(2131743805, null);
        og3Var7.b = ue6.M0(2131743797, null);
        og3Var7.c = (byte) 6;
        og3Var7.d = (byte) 0;
        og3Var7.e = false;
        og3Var7.f = false;
        og3Var7.g = (byte) 0;
        og3Var7.h = currentTimeMillis - 21600;
        og3Var7.i = true;
        og3Var7.j = false;
        og3Var7.k = -1;
        arrayList.add(og3Var7);
        og3 og3Var8 = new og3();
        og3Var8.a = ue6.M0(2131743804, null);
        og3Var8.b = ue6.M0(2131743796, null);
        og3Var8.c = (byte) 0;
        og3Var8.d = (byte) 0;
        og3Var8.e = false;
        og3Var8.f = false;
        og3Var8.g = (byte) 0;
        og3Var8.h = currentTimeMillis - 25200;
        og3Var8.i = true;
        og3Var8.j = false;
        og3Var8.k = -1;
        arrayList.add(og3Var8);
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
    private final void G(zc9 zc9Var, int i) {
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
        int i31 = zc9Var.f;
        if (i31 == 0) {
            li5 li5Var = (li5) zc9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                li5Var.setText(ue6.M0(2131747623, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                li5Var.setText(ue6.M0(2131748965, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                li5Var.setText(ue6.M0(2131750842, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                li5Var.setText(ue6.M0(2131747605, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                li5Var.setText(ue6.M0(2131745832, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                li5Var.setText(ue6.M0(2131742918, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                li5Var.setText(ue6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    li5Var.setText(ue6.M0(2131745051, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            bqb bqbVar = (bqb) zc9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = fg7.s1(i2).X3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                bqbVar.f(ue6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                bqbVar.f(ue6.M0(2131748960, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                bqbVar.f(ue6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                bqbVar.g(ue6.M0(2131748964, null), ue6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                bqbVar.f(ue6.M0(2131751747, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                bqbVar.f(ue6.M0(2131746942, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                bqbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                bqbVar.g(ue6.M0(2131747590, "NotificationsService"), ue6.M0(2131747587, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.H3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                bqbVar.g(ue6.M0(2131747589, "NotificationsServiceConnection"), ue6.M0(2131747588, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.I3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                bqbVar.f(ue6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                bqbVar.f(ue6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                bqbVar.f(ue6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                bqbVar.f(ue6.M0(2131748959, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                bqbVar.f(ue6.M0(2131743256, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                bqbVar.f(ue6.M0(2131754287, "AllAccounts"), fg7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            iqb iqbVar = (iqb) zc9Var.a;
            iqbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                iqbVar.a(ue6.M0(2131745826, "ResetAllNotifications"), ue6.M0(2131743528, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    nqb nqbVar = (nqb) zc9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        nqbVar.setText(ue6.M0(2131745050, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            vrb vrbVar = (vrb) zc9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = fg7.s1(i30).X3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", ue6.M0(2131751556, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = ue6.M0(2131747869, "NoSound");
                }
                vrbVar.c(ue6.M0(2131742880, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    vrbVar.c(ue6.M0(2131745989, "RepeatNotifications"), i32 == 0 ? ue6.M0(2131745988, "RepeatNotificationsNever") : i32 < 60 ? ue6.G(i32, "Minutes", new Object[0]) : ue6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                vrbVar.c(ue6.M0(2131743256, "Vibrate"), ue6.M0(2131743255, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                vrbVar.c(ue6.M0(2131743256, "Vibrate"), ue6.M0(2131745081, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                vrbVar.c(ue6.M0(2131743256, "Vibrate"), ue6.M0(2131743254, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                vrbVar.c(ue6.M0(2131743256, "Vibrate"), ue6.M0(2131748466, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                vrbVar.c(ue6.M0(2131743256, "Vibrate"), ue6.M0(2131747535, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        at7 at7Var = (at7) zc9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = fg7.s1(i15).X3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = ue6.M0(2131747592, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = ue6.M0(2131747646, null);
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
                        M0 = ue6.M0(2131747650, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = ue6.M0(2131747635, null);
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
                            sb.append(ue6.M0(2131747606, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(ue6.M0(2131747608, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = ue6.e1(i21);
                            sb.append(ue6.a0("NotificationsOffUntil", null, 2131747607, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(ue6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(ue6.M0(2131743901, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(ue6.M0(2131747608, "NotificationsOff"));
                        } else {
                            sb.append(ue6.M0(2131747606, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(ue6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(ue6.M0(2131747608, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(ue6.M0(2131747649, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ue6.M0(2131747648, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                at7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = ue6.M0(2131747621, null);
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
        at7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(zc9 zc9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = zc9Var.f;
        View view = zc9Var.a;
        boolean z = true;
        if (i9 == 0) {
            bqb bqbVar = (bqb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                bqbVar.f(ue6.M0(2131743515, null), wja.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                bqbVar.f(ue6.M0(2131745556, null), wja.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = ue6.M0(2131742803, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    bqbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = ue6.M0(2131742804, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            bqbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            vrb vrbVar = (vrb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                vrbVar.b(ue6.M0(2131752517, null), true);
                if (wja.r.isEmpty()) {
                    int i10 = etb.E6;
                    vrbVar.setTag(Integer.valueOf(i10));
                    cub.X(vrbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = etb.G6;
                    vrbVar.setTag(Integer.valueOf(i11));
                    cub.X(vrbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = wja.x;
                vrbVar.c(ue6.M0(2131753785, null), i12 == 0 ? ue6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? ue6.a0("AutoLockInTime", null, 2131753783, ue6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? ue6.a0("AutoLockInTime", null, 2131753783, ue6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : ue6.a0("AutoLockInTime", null, 2131753783, ue6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = etb.G6;
                vrbVar.setTag(Integer.valueOf(i13));
                cub.X(vrbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                vrbVar.b(ue6.M0(2131751390, null), false);
                int i14 = etb.q7;
                vrbVar.setTag(Integer.valueOf(i14));
                cub.X(vrbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    b38 b38Var = (b38) view;
                    b38Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    b38Var.a.d();
                    return;
                }
                return;
            }
            li5 li5Var = (li5) view;
            li5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                li5Var.setText(ue6.M0(2131745558, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    li5Var.setText(ue6.M0(2131742716, null));
                    return;
                }
                return;
            }
        }
        nqb nqbVar = (nqb) view;
        if (i == passcodeActivity.H) {
            nqbVar.setText(ue6.M0(2131747369, null));
            nqbVar.setBackground(null);
            nqbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            nqbVar.setText(ue6.M0(2131753782, null));
            nqbVar.getTextView().setGravity(ue6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            nqbVar.setText(ue6.M0(2131742715, null));
            nqbVar.getTextView().setGravity(ue6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            nqbVar.setText(ue6.M0(2131745557, null));
            nqbVar.getTextView().setGravity(ue6.a0 ? 5 : 3);
        }
    }

    private final void I(zc9 zc9Var, int i) {
        md8 md8Var = (md8) this.e;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                vc8 vc8Var = (vc8) view;
                vc8Var.setTag(Integer.valueOf(i));
                if (i == md8Var.E) {
                    vc8Var.a(md8Var.O, ue6.M0(2131743754, null));
                    return;
                } else {
                    if (i == md8Var.F) {
                        vc8Var.a(md8Var.P, ue6.M0(2131743755, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        xc8 xc8Var = (xc8) view;
        xc8Var.setTag(Integer.valueOf(i));
        if (i == md8Var.b) {
            xc8Var.a(ue6.M0(2131751083, null), 0, md8Var.H);
            return;
        }
        if (i == md8Var.r) {
            xc8Var.a(ue6.M0(2131749048, null), -100, md8Var.Q);
            return;
        }
        if (i == md8Var.d) {
            xc8Var.a(ue6.M0(2131751726, null), -100, md8Var.J);
            return;
        }
        if (i == md8Var.c) {
            xc8Var.a(ue6.M0(2131750814, null), -100, md8Var.I);
            return;
        }
        if (i == md8Var.f) {
            xc8Var.a(ue6.M0(2131742494, null), -100, md8Var.K);
            return;
        }
        if (i == md8Var.e) {
            xc8Var.a(ue6.M0(2131745662, null), -100, md8Var.L);
            return;
        }
        if (i == md8Var.w) {
            xc8Var.a(ue6.M0(2131743163, null), 0, md8Var.S);
            return;
        }
        if (i == md8Var.s) {
            xc8Var.a(ue6.M0(2131745180, null), -100, md8Var.R);
            return;
        }
        if (i == md8Var.x) {
            xc8Var.a(ue6.M0(2131749287, null), 0, md8Var.T);
            return;
        }
        if (i == md8Var.y) {
            xc8Var.a(ue6.M0(2131745082, null), 0, md8Var.V);
        } else if (i == md8Var.h) {
            xc8Var.a(ue6.M0(2131750803, null), 0, md8Var.M);
        } else if (i == md8Var.n) {
            xc8Var.a(ue6.M0(2131745008, null), 0, md8Var.N);
        }
    }

    private final void J(zc9 zc9Var, int i) {
        boolean Q0;
        ud8 ud8Var = (ud8) this.e;
        hr6 hr6Var = ud8Var.K;
        ArrayList arrayList = ud8Var.n;
        ArrayList arrayList2 = ud8Var.c;
        HashMap hashMap = ud8Var.b;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            nc8 nc8Var = (nc8) view;
            nc8Var.setItemSize(ud8Var.S);
            ne0 imageView = nc8Var.getImageView();
            nc8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (hr6Var != null) {
                rr6 rr6Var = (rr6) hr6Var.e.get(i);
                nc8Var.e(rr6Var, arrayList2.size() > 1, true, false, false);
                int i3 = rr6Var.C;
                nc8Var.c(ud8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(rr6Var.I);
            } else {
                vr6 vr6Var = (vr6) ud8Var.f.get(i);
                nc8Var.f(vr6Var);
                nc8Var.getVideoInfoContainer().setVisibility(4);
                nc8Var.c(ud8Var.e ? arrayList2.indexOf(vr6Var.B) : -1, hashMap.containsKey(vr6Var.B), false);
                Q0 = PhotoViewer.Q0(vr6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            nc8Var.getCheckBox().setVisibility((ud8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = ud8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            rr6 rr6Var2 = (rr6) hr6Var.e.get(i);
            yja yjaVar = (yja) view;
            yjaVar.setPhotoEntry(rr6Var2);
            yjaVar.b(hashMap.containsKey(Integer.valueOf(rr6Var2.C)), false);
            yjaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            xpb xpbVar = (xpb) view;
            if (i < arrayList.size()) {
                xpbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                xpbVar.o(R.drawable.msg_clear_recent, ue6.M0(2131752024, null), false);
            }
        }
    }

    private final void K(zc9 zc9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        zd8 zd8Var = (zd8) zc9Var.a;
        int M = gl.M(85.0f);
        int M2 = i != 0 ? gl.M(6.0f) : 0;
        zd8Var.f = M;
        qh2 qh2Var = zd8Var.c;
        ne0 ne0Var = zd8Var.a;
        yd8 yd8Var = zd8Var.e;
        zd8Var.h = M2;
        ((FrameLayout.LayoutParams) zd8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) ne0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) yd8Var.getLayoutParams()).rightMargin = M2;
        ne0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof rr6)) {
            if (obj instanceof vr6) {
                vr6 vr6Var = (vr6) obj;
                zd8Var.setTag(vr6Var);
                zd8Var.setImage(vr6Var);
                yd8Var.setVisibility(4);
                qh2Var.a.f(-1, true, false);
                qh2Var.setVisibility(0);
                return;
            }
            return;
        }
        rr6 rr6Var = (rr6) obj;
        int i2 = rr6Var.C;
        zd8Var.setTag(rr6Var);
        yd8Var.setVisibility(4);
        String str = rr6Var.c;
        if (str != null) {
            ne0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (rr6Var.I != null) {
            ne0Var.s(rr6Var.J, rr6Var.K, true);
            if (!rr6Var.b || rr6Var.d()) {
                StringBuilder l = nm9.l(i2, "thumb://", ":");
                l.append(rr6Var.I);
                ne0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                yd8Var.setVisibility(0);
                zd8Var.d.setText(gl.h0(rr6Var.E, false, false));
                ne0Var.p("vthumb://" + i2 + ":" + rr6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            ne0Var.setImageResource(R.drawable.nophotos);
        }
        qh2Var.a.f(-1, true, false);
        qh2Var.setVisibility(0);
    }

    private final void L(zc9 zc9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        switch (i4) {
            case 1:
                vrb vrbVar = (vrb) view;
                cub.X(vrbVar.getTextView(), etb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    vrbVar.b(ue6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    cub.X(vrbVar.getTextView(), etb.p7, null);
                    vrbVar.b(ue6.M0(2131751537, null), false);
                    break;
                }
                break;
            case 2:
                li5 li5Var = (li5) view;
                if (i == proxyListActivity.h) {
                    li5Var.setText(ue6.M0(2131746319, null));
                    break;
                }
                break;
            case 3:
                bqb bqbVar = (bqb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    bqbVar.f(ue6.M0(2131743425, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    bqbVar.f(ue6.M0(2131743427, null), wja.W0, true);
                    break;
                }
                break;
            case 4:
                nqb nqbVar = (nqb) view;
                if (i == proxyListActivity.y) {
                    nqbVar.setText(ue6.M0(2131746317, null));
                    break;
                }
                break;
            case 5:
                a29 a29Var = (a29) view;
                vja vjaVar = (vja) arrayList2.get(i - proxyListActivity.n);
                a29Var.setProxy(vjaVar);
                a29Var.setChecked(wja.x1 == vjaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                a29Var.h = contains;
                a29Var.f.a(contains, false);
                a29Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    zra zraVar = (zra) view;
                    ArrayList arrayList3 = new ArrayList(b29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = ue6.a0(null, null, 2131746316, arrayList3.get(i5));
                    }
                    zraVar.setCallback(new af8((byte) 10));
                    zraVar.b(wja.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(zc9 zc9Var, int i) {
        TextView textView;
        epa epaVar = (epa) this.e;
        int i2 = zc9Var.f;
        if (i2 == 0) {
            ((bpa) zc9Var.a).setDialog(epa.y0(i - 1));
        } else {
            if (i2 != 1 || (textView = epaVar.k1) == null) {
                return;
            }
            textView.setText(ue6.a0("SharingLiveLocationTitle", null, 2131745107, ue6.G(og6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(zc9 zc9Var, int i) {
        ckb ckbVar = (ckb) zc9Var.a;
        dkb dkbVar = (dkb) this.d;
        ArrayList arrayList = dkbVar.x;
        String str = arrayList == null ? null : ((jv6) arrayList.get(i)).a;
        int direction = dkbVar.getDirection();
        int i2 = ckb.h;
        ckbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            ckbVar.setImageDrawable(yw3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = ckbVar.b;
                if (!(drawable instanceof vl) || ((vl) drawable).h() != parseLong) {
                    ckbVar.setImageDrawable(vl.m(dgc.t0, parseLong, null, ckbVar.f.d()));
                }
            } catch (Exception unused) {
                ckbVar.setImageDrawable(null);
            }
        }
        if (ckbVar.d != direction) {
            ckbVar.d = direction;
            ckbVar.requestLayout();
        }
    }

    private final void O(zc9 zc9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (zc9Var.f == 0) {
            tg3 tg3Var = (tg3) zc9Var.a;
            tg3Var.t2 = i != arrayList.size() - 1;
            tg3Var.setDialog((og3) arrayList.get(i));
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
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
        int i18;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = zc9Var.b();
                if (b2 != 1) {
                    i = ((e) ((eu9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = zc9Var.b();
                b82 b82Var = (b82) obj;
                if (b3 == b82Var.G0 || b3 == b82Var.S0 || b3 == b82Var.N0 || b3 == b82Var.R0 || b3 == b82Var.O0 || b3 == b82Var.T0 || b3 == b82Var.P0 || b3 == b82Var.Q0 || b3 == b82Var.U0 || b3 == b82Var.V0 || b3 == b82Var.Z0.b || b3 == b82Var.Y0.b || b3 == b82Var.X0) {
                    break;
                }
                break;
            case 2:
                int b4 = zc9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i2 = dataAutoDownloadActivity.photosRow;
                if (b4 != i2) {
                    i3 = dataAutoDownloadActivity.videosRow;
                    if (b4 != i3) {
                        i4 = dataAutoDownloadActivity.filesRow;
                        if (b4 != i4) {
                            i5 = dataAutoDownloadActivity.storiesRow;
                            if (b4 != i5) {
                            }
                        }
                    }
                }
                break;
            case 3:
                int b5 = zc9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s) {
                    i6 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b5 != i6 && b5 != dataSettingsActivity.w) {
                        i7 = dataSettingsActivity.proxyRow;
                        if (b5 != i7) {
                            i8 = dataSettingsActivity.clearDraftsRow;
                            if (b5 != i8 && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n) {
                                i9 = dataSettingsActivity.saveToGalleryGroupsRow;
                                if (b5 != i9) {
                                    i10 = dataSettingsActivity.saveToGalleryPeerRow;
                                    if (b5 != i10) {
                                        i11 = dataSettingsActivity.saveToGalleryChannelsRow;
                                        if (b5 != i11) {
                                            i12 = dataSettingsActivity.resetDownloadRow;
                                            if (b5 != i12) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 6:
                if (zo8.G(3)[zc9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = zc9Var.b();
                al6 al6Var = (al6) obj;
                if (b6 == al6Var.c || b6 == al6Var.d || b6 == al6Var.e || b6 == al6Var.f || b6 == al6Var.h || b6 == al6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = zc9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = zc9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i13 = passcodeActivity.fingerprintRow;
                if (b8 != i13) {
                    i14 = passcodeActivity.autoLockRow;
                    if (b8 != i14 && b8 != passcodeActivity.O) {
                        i15 = passcodeActivity.changePasscodeRow;
                        if (b8 != i15) {
                            i16 = passcodeActivity.disablePasscodeRow;
                            if (b8 != i16 && b8 != passcodeActivity.K && b8 != passcodeActivity.L) {
                            }
                        }
                    }
                }
                break;
            case 12:
                ud8 ud8Var = (ud8) obj;
                if (ud8Var.K == null) {
                    if (TextUtils.isEmpty(ud8Var.w)) {
                        if (zc9Var.f != 3) {
                        }
                    } else if (zc9Var.b() >= ud8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = zc9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (zc9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (zc9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        lqa lqaVar;
        lqa lqaVar2;
        lqa lqaVar3;
        lqa lqaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        lqaVar = ((e) proxyListActivity).simpleActionBar;
        boolean N = lqaVar.N();
        if (size <= 0) {
            if (N) {
                lqaVar2 = ((e) proxyListActivity).simpleActionBar;
                lqaVar2.M();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        lqaVar3 = ((e) proxyListActivity).simpleActionBar;
        lqaVar3.Z(size, N);
        if (N) {
            return;
        }
        lqaVar4 = ((e) proxyListActivity).simpleActionBar;
        lqaVar4.g0();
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

    public final void P(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        vja vjaVar = (vja) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(vjaVar)) {
            arrayList.remove(vjaVar);
        } else {
            arrayList.add(vjaVar);
        }
        h(i, 1);
        E();
    }

    @Override // cc9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((b82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((fi4) obj).h.size();
            case 5:
                int size = ((bj4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((jn4) obj).F.size();
            case 7:
                return ((al6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((gc8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((md8) obj).G;
            case 12:
                ud8 ud8Var = (ud8) obj;
                ArrayList arrayList = ud8Var.n;
                ArrayList arrayList2 = ud8Var.f;
                hr6 hr6Var = ud8Var.K;
                if (hr6Var != null) {
                    return hr6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!ud8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(ud8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                rh8 rh8Var = photoViewer.d;
                if (rh8Var == null || rh8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return og6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((dkb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((aoc) obj).h.size();
        }
    }

    @Override // cc9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((fi4) obj).m0.get(i);
                break;
            case 11:
            case 12:
                return i;
            case 14:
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
                return ((vja) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((dkb) this.d).x == null) {
                    return 0L;
                }
                return ((jv6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((xnc) ((aoc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // cc9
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
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                return i == 2 ? 2 : 3;
            case 1:
                b82 b82Var = (b82) obj;
                if (i == b82Var.N0 || i == b82Var.R0 || i == b82Var.S0 || i == b82Var.O0 || i == b82Var.P0 || i == b82Var.Q0 || i == b82Var.T0 || i == b82Var.Y0.b || i == b82Var.Z0.b) {
                    return 10;
                }
                if (i == b82Var.x0 || i == b82Var.E0 || i == b82Var.I0 || i == b82Var.A0) {
                    return 0;
                }
                if (i == b82Var.D0) {
                    return 1;
                }
                if (i == b82Var.H0 || i == b82Var.J0 || i == b82Var.C0 || i == b82Var.W0) {
                    return 2;
                }
                if (i == b82Var.G0 || i == b82Var.U0 || i == b82Var.X0) {
                    return 3;
                }
                if (i == b82Var.y0) {
                    return 4;
                }
                if (i == b82Var.z0) {
                    return 11;
                }
                if (i == b82Var.B0) {
                    return 7;
                }
                if (i == b82Var.K0 || i == b82Var.L0 || i == b82Var.V0) {
                    return 6;
                }
                if (i == b82Var.M0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 2:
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
            case 3:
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
            case 4:
            case 5:
                return 0;
            case 6:
                return zo8.F(((bn4) ((jn4) obj).F.get(i)).b);
            case 7:
                al6 al6Var = (al6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == al6Var.c || i == al6Var.d || i == al6Var.e || i == al6Var.f || i == al6Var.h) {
                    return 1;
                }
                if (i == al6Var.n) {
                    return 2;
                }
                return i == al6Var.r ? 3 : 4;
            case 8:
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
            case 9:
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
            case 10:
                return 0;
            case 11:
                md8 md8Var = (md8) obj;
                return (i == md8Var.E || i == md8Var.F) ? 1 : 0;
            case 12:
                ud8 ud8Var = (ud8) obj;
                ArrayList arrayList = ud8Var.f;
                if (ud8Var.Z) {
                    return 2;
                }
                if (ud8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != ud8Var.n.size() ? 3 : 4;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 13:
                return 0;
            case 14:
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
            case 15:
                return i != 0 ? 0 : 1;
            case 16:
            default:
                return super.d(i);
            case 17:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 18:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0654  */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        int i2;
        boolean z;
        String G;
        int i3;
        int i4;
        int i5;
        int i6;
        String M0;
        int i7;
        int i8;
        rr3 o;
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
        String M02;
        int i23;
        int i24;
        rr3 o2;
        int i25;
        boolean z2;
        boolean z3;
        int i26;
        boolean z4;
        int i27;
        String str;
        CharSequence charSequence;
        int i28;
        int i29;
        String M03;
        int i30;
        CharSequence c;
        int i31;
        boolean a;
        CharSequence charSequence2;
        int i32;
        xpb xpbVar;
        int i33;
        znc zncVar;
        byte b = this.c;
        Object obj = this.d;
        char c2 = 4;
        Object obj2 = this.e;
        r8 = false;
        r8 = false;
        boolean z5 = false;
        int i34 = 0;
        int i35 = 0;
        r8 = false;
        boolean z6 = false;
        boolean z7 = true;
        switch (b) {
            case 0:
                i2 = ((e) ((eu9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = zc9Var.f;
                View view = zc9Var.a;
                if (i36 == 0) {
                    ((li5) view).setText(ue6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((bqb) view).f(ue6.M0(2131753903, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    vrb vrbVar = (vrb) view;
                    vrbVar.setEnabled(v0);
                    vrbVar.c(ue6.M0(2131753907, null), ue6.M0(((o30) lnd.c.a()) == o30.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((nqb) view).setText(ue6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                b82 b82Var = (b82) obj2;
                boolean z8 = b82Var.q0;
                iic iicVar = b82Var.Y0;
                iic iicVar2 = b82Var.Z0;
                atb atbVar = b82Var.c;
                boolean z9 = b82Var.J;
                int i37 = zc9Var.f;
                View view2 = zc9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        nm8 nm8Var = (nm8) view2;
                                        nm8Var.setDivider(false);
                                        if (i == b82Var.N0) {
                                            nm8Var.a(ue6.M0(2131746838, null), ue6.M0(2131746837, null), oo5.c, R.drawable.filled_poll_view_24, !b82Var.m0);
                                        } else {
                                            if (i == b82Var.R0) {
                                                nm8Var.a(ue6.M0(2131746863, null), ue6.M0(2131746862, null), oo5.f, R.drawable.filled_poll_multiple_24, b82Var.n0);
                                            } else if (i == b82Var.P0) {
                                                nm8Var.a(ue6.M0(2131746861, null), ue6.M0(2131746860, null), oo5.w, R.drawable.filled_poll_revote_24, b82Var.g0);
                                            } else if (i == b82Var.O0) {
                                                nm8Var.a(ue6.M0(2131746865, null), ue6.M0(2131746864, null), oo5.s, R.drawable.filled_poll_add_24, b82Var.i0);
                                            } else if (i == b82Var.Q0) {
                                                nm8Var.a(ue6.M0(2131746836, null), ue6.M0(2131746835, null), oo5.h, R.drawable.filled_poll_shuffle_24, b82Var.h0);
                                            } else if (i == b82Var.S0) {
                                                nm8Var.a(ue6.M0(2131746840, null), ue6.M0(2131746839, null), oo5.n, R.drawable.filled_poll_correct_24, b82Var.o0);
                                            } else if (i == iicVar2.b) {
                                                nm8Var.a(ue6.M0(2131746851, null), ue6.M0(2131746850, null), oo5.e, R.drawable.filled_location, iicVar2.a);
                                            } else if (i == iicVar.b) {
                                                nm8Var.a(ue6.M0(2131746843, null), ue6.M0(2131746842, null), oo5.d, R.drawable.msg_folders_groups, iicVar.a);
                                            } else if (i == b82Var.T0) {
                                                nm8Var.a(ue6.M0(2131746849, null), ue6.M0(2131746848, null), oo5.r, R.drawable.filled_poll_deadline_24, (b82Var.j0 == 0 && b82Var.k0 == 0) ? false : true);
                                                nm8Var = nm8Var;
                                                nm8Var.setDivider((b82Var.j0 == 0 && b82Var.k0 == 0) ? false : true);
                                            }
                                            nm8Var = nm8Var;
                                        }
                                        if (i == b82Var.S0) {
                                            nm8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == b82Var.O0) {
                                            Switch checkBox = nm8Var.getCheckBox();
                                            if (!b82Var.o0 && !b82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            nm8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                xpb xpbVar2 = (xpb) view2;
                                if (i == b82Var.X0) {
                                    String M04 = ue6.M0(2131746859, null);
                                    ArrayList arrayList = b82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        G = ue6.M0(2131745526, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = ue6.i0(2131750473, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = ue6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    xpbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == b82Var.U0) {
                                    b82Var.i0(xpbVar2, false);
                                    break;
                                } else {
                                    xpbVar2.g(-1, etb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v02 = etb.v0(etb.N6, atbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v02, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.k7, atbVar), mode));
                                    b82Var.A1 = drawable;
                                    b82Var.B1 = drawable2;
                                    xpbVar2.p(ue6.M0(z9 ? 2131743708 : 2131754464, null), new co2(drawable, drawable2), false);
                                    xpbVar2.x = 20;
                                    xpbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            nqb nqbVar = (nqb) view2;
                            nqbVar.setFixedSize(0);
                            new co2(new ColorDrawable(etb.v0(etb.a7, atbVar)), etb.W0(context, R.drawable.greydivider_bottom, etb.b7)).x = true;
                            if (i == b82Var.C0) {
                                nqbVar.setText(ue6.M0(2131754465, null));
                                break;
                            } else if (i == b82Var.J0) {
                                nqbVar.setFixedSize(12);
                                nqbVar.setText(null);
                                break;
                            } else {
                                int i38 = b82Var.V - b82Var.b0;
                                if (i38 <= 0) {
                                    nqbVar.setText(ue6.M0(z9 ? 2131743748 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    nqbVar.setText(ue6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == b82Var.W0) {
                                    nqbVar.setText(ue6.M0(2131746852, null));
                                    break;
                                } else {
                                    nqbVar.setText(ue6.a0(null, null, 2131754463, ue6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        bqb bqbVar = (bqb) view2;
                        if (i == b82Var.K0) {
                            bqbVar.f(ue6.M0(2131743733, null), b82Var.r0, b82Var.L0 != -1);
                            bqbVar.e(null, true);
                            break;
                        } else if (i == b82Var.L0) {
                            bqbVar.f(ue6.M0(2131743732, null), b82Var.s0, false);
                            bqbVar.e(null, true);
                            break;
                        } else if (i == b82Var.V0) {
                            bqbVar.f(ue6.M0(2131746853, null), b82Var.l0, false);
                            bqbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    li5 li5Var = (li5) view2;
                    if (i == b82Var.x0) {
                        li5Var.getTextView().setGravity(19);
                        li5Var.setText(ue6.M0(z9 ? 2131743694 : 2131746879, null));
                        break;
                    } else if (i == b82Var.A0) {
                        li5Var.getTextView().setGravity(19);
                        li5Var.setText(ue6.M0(2131754466, null));
                        break;
                    } else {
                        li5Var.getTextView().setGravity((ue6.a0 ? 5 : 3) | 16);
                        if (i == b82Var.E0) {
                            if (z8) {
                                li5Var.setText(ue6.M0(2131746161, null));
                                break;
                            } else {
                                li5Var.setText(ue6.M0(z9 ? 2131743712 : 2131754231, null));
                                break;
                            }
                        } else if (i == b82Var.I0) {
                            li5Var.setText(ue6.M0(2131745210, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                rr3 rr3Var = dataAutoDownloadActivity.H;
                int i40 = zc9Var.f;
                View view3 = zc9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    nqb nqbVar2 = (nqb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        nqbVar2.setText(ue6.M0(2131753828, null));
                                        nqbVar2.setFixedSize(0);
                                        nqbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                nqbVar2.setText(ue6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                nqbVar2.setText(ue6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                nqbVar2.setText(ue6.M0(2131753806, null));
                                            }
                                            nqbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            nqbVar2.setText(null);
                                            nqbVar2.setFixedSize(12);
                                            nqbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                at7 at7Var = (at7) view3;
                                at7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = ue6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = ue6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = ue6.M0(2131753794, null);
                                            at7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = ue6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = sr3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = sr3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = sr3.q(i8).o();
                                }
                                long j = o.b[sr3.x(i7)];
                                StringBuilder sb = new StringBuilder();
                                i10 = dataAutoDownloadActivity.storiesRow;
                                if (i != i10) {
                                    i11 = 0;
                                    int i41 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i41 < iArr.length) {
                                            if ((iArr[i41] & i7) != 0) {
                                                if (sb.length() != 0) {
                                                    sb.append(", ");
                                                }
                                                if (i41 == 0) {
                                                    sb.append(ue6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(ue6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(ue6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(ue6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(ue6.M0(2131753811, null));
                                            } else {
                                                sb.append(ue6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, gl.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(ue6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(ue6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(ue6.a0("AutoDownloadOnUpToFor", null, 2131753805, gl.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(ue6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(ue6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    at7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                at7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.r0((zra) view3);
                            break;
                        }
                    } else {
                        li5 li5Var2 = (li5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            li5Var2.setText(ue6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            li5Var2.setText(ue6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    bqb bqbVar2 = (bqb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        bqbVar2.setDrawCheckRipple(true);
                        bqbVar2.f(ue6.M0(2131753815, null), rr3Var.g, false);
                        bqbVar2.setTag(Integer.valueOf(rr3Var.g ? etb.f6 : etb.e6));
                        cub.h(rr3Var.g ? etb.f6 : etb.e6, null, bqbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = zc9Var.f;
                View view4 = zc9Var.a;
                switch (i42) {
                    case 1:
                        vrb vrbVar2 = (vrb) view4;
                        vrbVar2.setCanDisable(false);
                        cub.X(vrbVar2.getTextView(), etb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            vrbVar2.setIcon(0);
                            int i43 = fg7.e1().getInt("VoipDataSaving", gqc.c());
                            vrbVar2.c(ue6.M0(2131742868, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : ue6.M0(2131743435, null) : ue6.M0(2131743438, null) : ue6.M0(2131743436, null) : ue6.M0(2131743437, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                vrbVar2.setIcon(0);
                                vrbVar2.b(ue6.M0(2131746315, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    vrbVar2.setIcon(0);
                                    vrbVar2.setCanDisable(true);
                                    cub.X(vrbVar2.getTextView(), etb.p7, null);
                                    vrbVar2.b(ue6.M0(2131745825, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        vrbVar2.setIcon(0);
                                        vrbVar2.b(ue6.M0(2131746557, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        li5 li5Var3 = (li5) view4;
                        if (i == dataSettingsActivity.d) {
                            li5Var3.setText(ue6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            li5Var3.setText(ue6.M0(2131751633, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            li5Var3.setText(ue6.M0(2131752569, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            li5Var3.setText(ue6.M0(2131746325, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            li5Var3.setText(ue6.M0(2131744078, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            li5Var3.setText(ue6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            li5Var3.setText(ue6.M0(2131745633, null));
                            break;
                        }
                        break;
                    case 3:
                        bqb bqbVar3 = (bqb) view4;
                        if (i == dataSettingsActivity.E) {
                            bqbVar3.f(ue6.M0(2131751101, null), wja.x0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                bqbVar3.f("(beta only) Show MKV as Video", wja.z0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                bqbVar3.f("(beta only) Stream All Videos", wja.y0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = ue6.M0(2131753750, null);
                                boolean z11 = wja.a;
                                bqbVar3.f(M05, mb6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = ue6.M0(2131753748, null);
                                boolean z12 = wja.a;
                                bqbVar3.f(M06, mb6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        nqb nqbVar3 = (nqb) view4;
                        if (i == dataSettingsActivity.I) {
                            nqbVar3.setText(ue6.M0(2131751115, null));
                            break;
                        }
                        break;
                    case 5:
                        at7 at7Var2 = (at7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = ue6.M0(2131745634, null);
                            ey9 ey9Var = c4f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = ey9Var.c(i32);
                            a = c4f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = ue6.M0(2131745641, null);
                                ey9 ey9Var2 = c4f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = ey9Var2.c(i31);
                                a = c4f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = ue6.M0(2131745643, null);
                                    ey9 ey9Var3 = c4f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = ey9Var3.c(i30);
                                    z3 = c4f.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i44 = 0;
                                        boolean z13 = false;
                                        int i45 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            char c3 = c2;
                                            boolean z16 = z13;
                                            if (i44 < iArr2.length) {
                                                if (!z13) {
                                                    z16 = z13;
                                                    if ((iArr2[i44] & 1) != 0) {
                                                        i45++;
                                                        z16 = true;
                                                    }
                                                }
                                                if (!z14 && (iArr2[i44] & 4) != 0) {
                                                    i45++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i44] & 8) != 0) {
                                                    i45++;
                                                    z15 = true;
                                                }
                                                i44++;
                                                c2 = c3;
                                                z13 = z16;
                                                z14 = z14;
                                                z15 = z15;
                                            } else {
                                                if (!o2.g || i45 == 0) {
                                                    sb2.append(ue6.M0(2131747915, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(ue6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ue6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", gl.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ue6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", gl.j0(jArr[sr3.x(8)], true, false)));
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
                                    at7Var2.setAnimationsEnabled(true);
                                    at7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = ue6.M0(2131742429, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = sr3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = sr3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = ue6.M0(2131742431, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = sr3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = sr3.q(i27).p();
                                    } else {
                                        M02 = ue6.M0(2131742430, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = sr3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = sr3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        at7Var2.setAnimationsEnabled(true);
                                        at7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    at7Var2.setAnimationsEnabled(true);
                                    at7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        at7Var2.setAnimationsEnabled(true);
                        at7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        xpb xpbVar3 = (xpb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                xpbVar3.r(ue6.M0(2131744460, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                xpbVar = xpbVar3;
                                xpbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                xpbVar = xpbVar3;
                                String M07 = ue6.M0(2131744460, null);
                                long j2 = dataSettingsActivity.Y;
                                xpbVar.r(M07, j2 <= 0 ? "" : gl.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                xpbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            xpbVar = xpbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                a7b c4 = a7b.c(i33);
                                xpbVar.r(ue6.M0(2131748041, null), gl.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(wja.e0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(wja.e0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    xpbVar.r(ue6.M0(2131744464, null), ue6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748934 : 2131745555, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                xpbVar = xpbVar;
                            }
                        }
                        xpbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                di4 di4Var = (di4) zc9Var.a;
                int id = di4Var.b != null ? di4Var.getId() : -1;
                bi4 bi4Var = (bi4) ((fi4) obj2).h.get(i);
                di4Var.b = bi4Var;
                di4Var.e = i;
                di4Var.setContentDescription(bi4Var.b);
                di4Var.requestLayout();
                boolean z18 = di4Var.n;
                bi4 bi4Var2 = di4Var.b;
                if (z18 != (bi4Var2 != null && bi4Var2.g)) {
                    gm.release(di4Var, di4Var.r);
                    gm.release(di4Var, di4Var.P);
                    gm.release(di4Var, di4Var.R);
                    gm.release(di4Var, di4Var.T);
                    if (di4Var.m0) {
                        di4Var.r = gm.update(di4Var.b.g ? 26 : 0, di4Var, di4Var.r, di4Var.s);
                        di4Var.P = gm.update(di4Var.b.g ? 26 : 0, di4Var, di4Var.P, di4Var.Q);
                        di4Var.R = gm.update(di4Var.b.g ? 26 : 0, di4Var, di4Var.R, di4Var.S);
                        di4Var.T = gm.update(di4Var.b.g ? 26 : 0, di4Var, di4Var.T, di4Var.U);
                    }
                    di4Var.n = di4Var.b.g;
                }
                if (id != di4Var.getId()) {
                    di4Var.l0 = di4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                sx0 sx0Var = (sx0) zc9Var.a;
                bj4 bj4Var = (bj4) obj2;
                ArrayList arrayList2 = bj4Var.r1;
                ArrayList arrayList3 = bj4Var.q1;
                if (i < arrayList3.size()) {
                    cub.s(sx0Var.getImageView(), etb.J5, null, PorterDuff.Mode.MULTIPLY);
                    lf7 lf7Var = (lf7) arrayList3.get(i);
                    cub.X(sx0Var.getTextView(), etb.j5, null);
                    int i46 = lf7Var.g;
                    int i47 = fg7.t5;
                    int i48 = i46 & 31;
                    sx0Var.a(z77.A5(yw3.m(lf7Var.b, sx0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), lf7Var.c, sx0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new pp4(bj4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, lf7Var.m), false);
                    sx0Var.getTextView().setEmojiColor(etb.v0(etb.Fi, bj4Var.H0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!lf7Var.a(k5.a(bj4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    sx0Var.setChecked(z7);
                    break;
                } else {
                    sx0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = sx0Var.getImageView();
                    int i50 = etb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    cub.x(imageView, drawable3, i50, null, mode2);
                    cub.x(sx0Var.getImageView(), drawable4, etb.k7, null, mode2);
                    co2 co2Var = new co2(drawable3, drawable4);
                    cub.X(sx0Var.getTextView(), etb.q6, null);
                    sx0Var.a(ue6.M0(2131751673, null), 0, co2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = zc9Var.a;
                bn4 bn4Var = (bn4) ((jn4) obj2).F.get(i);
                int i51 = bn4Var.b;
                qn qnVar = bn4Var.f;
                String str2 = bn4Var.a;
                int F = zo8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            in4 in4Var = (in4) view5;
                            in4Var.f = str2.toString();
                            in4Var.d = ((Float) qnVar.get(null)).floatValue();
                            in4Var.b = bn4Var.d;
                            in4Var.c = bn4Var.e;
                            in4Var.e = qnVar;
                            in4Var.invalidate();
                            break;
                        }
                    } else {
                        li5 li5Var4 = (li5) view5;
                        li5Var4.setTextColor(etb.w0(null, etb.L6, false));
                        li5Var4.setText(str2);
                        break;
                    }
                } else {
                    ad adVar = (ad) view5;
                    adVar.setTextColor(etb.w0(null, etb.j5, false));
                    adVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                al6 al6Var = (al6) obj2;
                int i52 = zc9Var.f;
                View view6 = zc9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                nqb nqbVar4 = (nqb) view6;
                                if (i == al6Var.s) {
                                    nqbVar4.setText(ue6.M0(2131748485, null));
                                    break;
                                }
                            }
                        } else {
                            vrb vrbVar3 = (vrb) view6;
                            if (i == al6Var.r) {
                                cub.X(vrbVar3.getTextView(), etb.p7, null);
                                vrbVar3.b(ue6.M0(2131748484, null), false);
                                break;
                            }
                        }
                    } else {
                        iqb iqbVar = (iqb) view6;
                        if (i == al6Var.c) {
                            iqbVar.b(R.drawable.msg_contact_add, ue6.M0(2131754461, null), ue6.M0(2131754460, null), true);
                            break;
                        } else if (i == al6Var.d) {
                            iqbVar.b(R.drawable.msg_permissions, ue6.M0(2131745236, null), ue6.M0(2131745235, null), true);
                            break;
                        } else if (i == al6Var.e) {
                            iqbVar.b(R.drawable.msg_clearcache, ue6.M0(2131752055, null), ue6.M0(2131752051, null), true);
                            break;
                        } else if (i == al6Var.f) {
                            iqbVar.b(R.drawable.msg_newphone, ue6.M0(2131752510, null), ue6.M0(2131752509, null), true);
                            break;
                        } else if (i == al6Var.h) {
                            iqbVar.b(R.drawable.msg_help, ue6.M0(2131751740, null), ue6.M0(2131751739, null), false);
                            break;
                        }
                    }
                } else {
                    li5 li5Var5 = (li5) view6;
                    if (i == 0) {
                        li5Var5.setText(ue6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(zc9Var, i);
                break;
            case 9:
                H(zc9Var, i);
                break;
            case 10:
                xd8 xd8Var = (xd8) zc9Var.a;
                gc8 gc8Var = (gc8) obj2;
                xd8Var.setAlbumsCount(gc8Var.n);
                while (true) {
                    byte b2 = gc8Var.n;
                    if (i34 >= b2) {
                        xd8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < gc8Var.d.size()) {
                            xd8Var.a(i34, (hr6) gc8Var.d.get(i53));
                        } else {
                            xd8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(zc9Var, i);
                break;
            case 12:
                J(zc9Var, i);
                break;
            case 13:
                K(zc9Var, i);
                break;
            case 14:
                L(zc9Var, i);
                break;
            case 15:
                M(zc9Var, i);
                break;
            case 16:
                N(zc9Var, i);
                break;
            case 17:
                O(zc9Var, i);
                break;
            default:
                ync yncVar = (ync) zc9Var.a;
                aoc aocVar = (aoc) obj2;
                xnc xncVar = (xnc) aocVar.h.get(i);
                yncVar.a = xncVar;
                yncVar.setContentDescription(xncVar.b);
                yncVar.setAlpha(1.0f);
                yncVar.requestLayout();
                if (aocVar.n0 && (zncVar = aocVar.E) != null && zncVar.B(i)) {
                    z5 = true;
                }
                yncVar.setReordering(z5);
                break;
        }
    }

    @Override // cc9
    public final void v(zc9 zc9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = zc9Var.f;
                View view = zc9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    a29 a29Var = (a29) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != a29Var.h) {
                        a29Var.h = contains;
                        a29Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        a29Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (zc9Var.f != 3 || !list.contains(0)) {
                    t(zc9Var, i);
                    break;
                } else {
                    bqb bqbVar = (bqb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            bqbVar.setChecked(wja.W0);
                            break;
                        }
                    } else {
                        bqbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.v(zc9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [v72] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View li5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        View li5Var2;
        atb atbVar;
        atb atbVar2;
        atb atbVar3;
        atb atbVar4;
        atb atbVar5;
        View bqbVar;
        vc8 vc8Var;
        ViewGroup viewGroup2;
        View phaVar;
        FrameLayout frameLayout3;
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
                if (i == 0) {
                    frameLayout = new li5(context);
                } else if (i == 1) {
                    frameLayout = new bqb(context);
                } else if (i == 2) {
                    vrb vrbVar = new vrb(context);
                    vrbVar.setCanDisable(true);
                    frameLayout = vrbVar;
                } else {
                    frameLayout = new nqb(context);
                }
                frameLayout.setLayoutParams(new lc9(-1, -2));
                return new eb9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                b82 b82Var = (b82) obj;
                boolean z = b82Var.J;
                atb atbVar6 = b82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        li5Var = new li5((Context) obj2, etb.L6, 21, 15, false, b82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View phaVar2 = new pha(context2, (nm9) null);
                        new co2(new ColorDrawable(etb.v0(etb.a7, atbVar6)), etb.W0(context2, R.drawable.greydivider, etb.b7)).x = true;
                        li5Var = phaVar2;
                        break;
                    case 2:
                        i2 = -2;
                        li5Var = new nqb(context2, atbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        li5Var = new xpb(context2, atbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        w72 w72Var = new w72(this, (Context) obj2, b82Var.U ? 1 : 0, b82Var.c, i);
                        if (i == 11 && !z) {
                            w72Var.setTextRight(98);
                            ol8 b7 = w72Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b7.setOnClickListener(new View.OnClickListener(this) { // from class: v72
                                public final /* synthetic */ c30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = z2;
                                    c30 c30Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((b82) c30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((b82) c30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((b82) c30Var.e).l0(view4, (pm8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        w72Var.e();
                        w72Var.setIconsColor(etb.o7);
                        w72Var.c(new x72(this, w72Var, i));
                        li5Var = w72Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        z72 z72Var = new z72(this, (Context) obj2, b82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: v72
                            public final /* synthetic */ c30 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b8 = b5;
                                c30 c30Var = this.b;
                                switch (b8) {
                                    case 0:
                                        ((b82) c30Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((b82) c30Var.e).s0(-3);
                                        break;
                                    default:
                                        ((b82) c30Var.e).l0(view4, (pm8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, b82Var.c);
                        if (!z) {
                            z72Var.setTextRight(or7.V1);
                            z72Var.b().setOnClickListener(new fc1((Object) this, (Object) z72Var, (byte) 12));
                        }
                        int i4 = etb.o7;
                        z72Var.setIconsColor(i4);
                        qh2 qh2Var = z72Var.r;
                        if (qh2Var != null) {
                            qh2Var.getCheckBoxBase().i(gl.M(6.0f));
                            CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
                            float f = z72Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        z72Var.getCheckBox().b(-1, i4, etb.k7);
                        z72Var.c(new cz(this, z72Var, b5));
                        z72Var.setShowNextButton(true);
                        EditTextBoldCursor textView = z72Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, z72Var, b5));
                        textView.setOnKeyListener(new w6(z72Var, b5));
                        view = z72Var;
                        i2 = i3;
                        li5Var = view;
                        break;
                    case 6:
                        i2 = -2;
                        li5Var = new bqb(context2, atbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        y72 y72Var = new y72(this, context2, b82Var.U ? 1 : 0);
                        y72Var.e();
                        if (!z) {
                            y72Var.setTextRight(98);
                            y72Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: v72
                                public final /* synthetic */ c30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = b6;
                                    c30 c30Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((b82) c30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((b82) c30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((b82) c30Var.e).l0(view4, (pm8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        y72Var.setIconsColor(etb.o7);
                        y72Var.c(new cz(this, y72Var, b6));
                        li5Var = y72Var;
                        break;
                    case 8:
                        i3 = -2;
                        View u72Var = new u72(context2, false ? 1 : 0);
                        u72Var.setTag(-33024);
                        view = u72Var;
                        i2 = i3;
                        li5Var = view;
                        break;
                    case 9:
                        i3 = -2;
                        View sbVar = new sb(b2, context2, this);
                        sbVar.setTag(-33024);
                        view = sbVar;
                        i2 = i3;
                        li5Var = view;
                        break;
                    case 10:
                        i3 = -2;
                        nm8 nm8Var = new nm8(context2, atbVar6);
                        nm8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = nm8Var;
                        i2 = i3;
                        li5Var = view;
                        break;
                }
                return rw6.h(li5Var, li5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    bqb bqbVar2 = new bqb(context3);
                    bqbVar2.d(etb.g6, etb.O6, etb.P6, etb.Q6, etb.R6);
                    bqbVar2.setTypeface(gl.o());
                    bqbVar2.setHeight(56);
                    view2 = bqbVar2;
                } else if (i == 1) {
                    view2 = new pha(context3, (nm9) null);
                } else if (i == 2) {
                    view2 = new li5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new nqb(context3) : new at7(context3);
                } else {
                    zra zraVar = new zra(context3, null);
                    zraVar.setCallback(new ku2(this, (byte) 14));
                    view2 = zraVar;
                }
                return rw6.h(view2, view2, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View xpbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new xpb(context4) : new at7(context4) : new nqb(context4) : new bqb(context4) : new li5(context4, 22) : new vrb(context4) : new pha(context4, (nm9) null);
                return rw6.h(xpbVar, xpbVar, -1, -2);
            case 4:
                return new eb9(new di4((fi4) obj, (Context) obj2));
            case 5:
                sx0 sx0Var = new sx0(0, null, (Activity) obj2);
                sx0Var.setBackground(null);
                sx0Var.setLayoutParams(new lc9(-1, -2));
                return new eb9(sx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = zo8.F(zo8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new li5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new ad(launchActivity, null);
                } else {
                    in4 in4Var = new in4(launchActivity);
                    in4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    in4Var.h = textPaint;
                    textPaint.setTextSize(gl.M(16.0f));
                    p3a p3aVar = new p3a(launchActivity);
                    in4Var.a = p3aVar;
                    p3aVar.setReportChanges(true);
                    p3aVar.setDelegate(new th4(in4Var, b5));
                    p3aVar.setImportantForAccessibility(2);
                    in4Var.addView(p3aVar, vxe.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = in4Var;
                }
                frameLayout2.setLayoutParams(new lc9(-1, -2));
                return new eb9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View li5Var3 = new li5(context5);
                    cub.h(etb.d6, null, li5Var3);
                    view3 = li5Var3;
                } else if (i == 1) {
                    iqb iqbVar = new iqb(context5);
                    iqbVar.setMultilineDetail(true);
                    cub.h(etb.d6, null, iqbVar);
                    view3 = iqbVar;
                } else if (i == 2) {
                    view3 = new pha(context5, (nm9) null);
                } else if (i != 3) {
                    view3 = new nqb(context5);
                } else {
                    View vrbVar2 = new vrb(context5);
                    cub.h(etb.d6, null, vrbVar2);
                    view3 = vrbVar2;
                }
                return rw6.h(view3, view3, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    atbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    li5Var2 = new li5(context6, atbVar);
                } else if (i == 1) {
                    atbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    li5Var2 = new bqb(context6, atbVar2);
                } else if (i == 2) {
                    li5Var2 = new iqb(context6);
                } else if (i == 3) {
                    atbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    li5Var2 = new at7((Context) obj2, 21, 64, true, atbVar3);
                } else if (i == 4) {
                    li5Var2 = new pha(context6, (nm9) null);
                } else if (i != 5) {
                    atbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    li5Var2 = new nqb(context6, atbVar5);
                } else {
                    atbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    li5Var2 = new vrb(0, atbVar4, context6);
                }
                return new eb9(li5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    bqbVar = new bqb(context7);
                } else if (i == 1) {
                    bqbVar = new vrb(context7);
                } else if (i == 3) {
                    bqbVar = new li5(context7);
                } else if (i != 4) {
                    bqbVar = new nqb(context7);
                } else {
                    bqbVar = new b38(context7);
                    bqbVar.setTag(-33024);
                }
                return new eb9(bqbVar);
            case 10:
                Context context8 = (Context) obj2;
                xd8 xd8Var = new xd8(context8);
                xd8Var.e = new Paint();
                xd8Var.b = new hr6[4];
                xd8Var.a = new vd8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    xd8Var.a[i5] = new vd8(xd8Var, context8);
                    xd8Var.addView(xd8Var.a[i5]);
                    xd8Var.a[i5].setVisibility(4);
                    xd8Var.a[i5].setTag(Integer.valueOf(i5));
                    xd8Var.a[i5].setOnClickListener(new yu7(xd8Var, (byte) 14));
                }
                xd8Var.setDelegate(new s38(this, b4));
                return new eb9(xd8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    atb atbVar7 = ((md8) obj).J0;
                    xc8 xc8Var = new xc8(context9);
                    xc8Var.e = new f87(xc8Var, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    xc8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    xc8Var.addView(textView2, vxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    xc8Var.b = textView3;
                    cub.X(textView3, etb.qg, atbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    xc8Var.addView(textView3, vxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    zc8 zc8Var = new zc8(context9);
                    Paint paint = new Paint();
                    zc8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    zc8Var.b = paint2;
                    zc8Var.c = gl.M(16.0f);
                    zc8Var.d = 0;
                    zc8Var.e = 0.0f;
                    zc8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    xc8Var.c = zc8Var;
                    xc8Var.addView(zc8Var, vxe.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    xc8Var.setSeekBarDelegate(new s38(this, b3));
                    vc8Var = xc8Var;
                } else {
                    vc8 vc8Var2 = new vc8(context9);
                    vc8Var2.setOnClickListener(new yu7(this, (byte) 12));
                    vc8Var = vc8Var2;
                }
                return new eb9(vc8Var);
            case 12:
                ud8 ud8Var = (ud8) obj;
                boolean z3 = ud8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    nc8 nc8Var = new nc8(context10, null);
                    nc8Var.setDelegate(new rd8(this));
                    nc8Var.getCheckFrame().setVisibility(ud8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = nc8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new lc9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, vxe.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new yja(1, null, context10);
                } else if (i != 3) {
                    nq3 nq3Var = new nq3(context10, null);
                    nq3Var.setForceDarkTheme(z3);
                    viewGroup2 = nq3Var;
                } else {
                    xpb xpbVar2 = new xpb(23, context10, true);
                    xpbVar2.setLayoutParams(new lc9(-1, -2));
                    viewGroup2 = xpbVar2;
                    if (z3) {
                        cub.W(xpbVar2.a, ud8Var.w0, null);
                        cub.s(xpbVar2.e, etb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = xpbVar2;
                    }
                }
                return new eb9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                zd8 zd8Var = new zd8(context11);
                zd8Var.setWillNotDraw(false);
                ne0 ne0Var = new ne0(context11);
                zd8Var.a = ne0Var;
                ne0Var.setRoundRadius(gl.M(4.0f));
                zd8Var.addView(ne0Var, vxe.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                zd8Var.b = frameLayout5;
                zd8Var.addView(frameLayout5, vxe.e(42, 42, 53));
                yd8 yd8Var = new yd8(context11);
                zd8Var.e = yd8Var;
                yd8Var.setWillNotDraw(false);
                yd8Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
                zd8Var.addView(yd8Var, vxe.e(-1, 16, 83));
                yd8Var.addView(nf4.k(context11, R.drawable.ic_video), vxe.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                zd8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                yd8Var.addView(textView4, vxe.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                qh2 qh2Var2 = new qh2(24, null, context11);
                zd8Var.c = qh2Var2;
                qh2Var2.setDrawBackgroundAsArc(11);
                qh2Var2.b(etb.W9, etb.X9, etb.V9);
                zd8Var.addView(qh2Var2, vxe.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                qh2Var2.setVisibility(0);
                zd8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new yu7(this, (byte) 16));
                return new eb9(zd8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    phaVar = new pha(context12, (nm9) null);
                } else if (i == 1) {
                    phaVar = new vrb(context12);
                    cub.h(etb.d6, null, phaVar);
                } else if (i == 2) {
                    phaVar = new li5(context12);
                    cub.h(etb.d6, null, phaVar);
                } else if (i == 3) {
                    phaVar = new bqb(context12);
                    cub.h(etb.d6, null, phaVar);
                } else if (i == 4) {
                    phaVar = new nqb(context12);
                } else if (i != 6) {
                    phaVar = new a29((ProxyListActivity) obj, context12);
                    cub.h(etb.d6, null, phaVar);
                } else {
                    phaVar = new zra(context12, null);
                    cub.h(etb.d6, null, phaVar);
                }
                return rw6.h(phaVar, phaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                epa epaVar = (epa) obj;
                if (i != 0) {
                    FrameLayout bw8Var = new bw8(context13, r11);
                    bw8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    epaVar.k1 = textView5;
                    cub.X(textView5, etb.J5, epaVar.H0);
                    epaVar.k1.setTextSize(1, 14.0f);
                    epaVar.k1.setGravity(17);
                    epaVar.k1.setPadding(0, 0, 0, gl.M(8.0f));
                    bw8Var.addView(epaVar.k1, vxe.c(40.0f, -1));
                    frameLayout3 = bw8Var;
                } else {
                    frameLayout3 = new bpa(54, epaVar.H0, context13, false);
                }
                return new eb9(frameLayout3);
            case 16:
                return new eb9(new ckb((dkb) obj, ((dkb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View tg3Var = i == 0 ? new tg3(context14, false) : new zd6(context14);
                tg3Var.setLayoutParams(new lc9(-1, -2));
                return new eb9(tg3Var);
            default:
                return new eb9(new ync((aoc) obj, (Context) obj2));
        }
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                b82 b82Var = (b82) obj;
                yl8 yl8Var = b82Var.z1;
                boolean z = b82Var.J;
                int i2 = zc9Var.f;
                View view = zc9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                pm8 pm8Var = (pm8) view;
                                pm8Var.setTag(1);
                                CharSequence charSequence = b82Var.e0;
                                pm8Var.o(charSequence != null ? charSequence : "", ue6.M0(2131754467, null), false);
                                pm8Var.setTag(null);
                                if (!z) {
                                    pm8Var.e.a(yl8Var.b(-3), false);
                                }
                                b82Var.w0(zc9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = zc9Var.b();
                            pm8 pm8Var2 = (pm8) view;
                            pm8Var2.setTag(1);
                            pm8Var2.a.a(b82Var.n0, false);
                            int i3 = b2 - b82Var.F0;
                            pm8Var2.o(b82Var.W[i3], ue6.M0(z ? 2131743695 : 2131747488, null), true);
                            pm8Var2.setTag(null);
                            if (b82Var.w0 == b2) {
                                EditTextBoldCursor textView = pm8Var2.getTextView();
                                textView.requestFocus();
                                b82Var.d.w(textView);
                                b82Var.w0 = -1;
                            }
                            if (!z) {
                                pm8Var2.e.a(yl8Var.b(i3), false);
                            }
                            b82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        pm8 pm8Var3 = (pm8) view;
                        pm8Var3.setTag(1);
                        CharSequence charSequence2 = b82Var.d0;
                        pm8Var3.o(charSequence2 != null ? charSequence2 : "", ue6.M0(2131746163, null), false);
                        pm8Var3.setTag(null);
                        pm8Var3.e.a(yl8Var.b(-2), false);
                        b82Var.w0(zc9Var.b(), view);
                        break;
                    }
                } else {
                    pm8 pm8Var4 = (pm8) view;
                    pm8Var4.setTag(1);
                    CharSequence charSequence3 = b82Var.c0;
                    pm8Var4.o(charSequence3 != null ? charSequence3 : "", ue6.M0(z ? 2131743693 : 2131746162, null), true);
                    pm8Var4.setTag(null);
                    b82Var.w0(zc9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (zc9Var.f == 3) {
                    bqb bqbVar = (bqb) zc9Var.a;
                    int b3 = zc9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = wja.a;
                                            bqbVar.setChecked(mb6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = wja.a;
                                        bqbVar.setChecked(mb6.e(2048));
                                        break;
                                    }
                                } else {
                                    bqbVar.setChecked(wja.z0);
                                    break;
                                }
                            } else {
                                bqbVar.setChecked(wja.y0);
                                break;
                            }
                        } else {
                            bqbVar.setChecked(wja.x0);
                            break;
                        }
                    } else {
                        bqbVar.setChecked(wja.A0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (zc9Var.f == 3) {
                    bqb bqbVar2 = (bqb) zc9Var.a;
                    int b4 = zc9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            bqbVar2.setChecked(wja.W0);
                            break;
                        }
                    } else {
                        bqbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // cc9
    public final void z(zc9 zc9Var) {
        switch (this.c) {
            case 1:
                b82 b82Var = (b82) this.e;
                int i = zc9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((pm8) zc9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (b82Var.U) {
                            t72 t72Var = b82Var.O;
                            if (t72Var != null) {
                                t72Var.f();
                            }
                            b82Var.n0(true);
                        }
                        b82Var.s1 = null;
                        textView.clearFocus();
                        b82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public c30(jn4 jn4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = jn4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ c30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public c30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}

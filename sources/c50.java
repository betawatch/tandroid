// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.RingtoneManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c50 implements jt3 {
    public int a;

    public /* synthetic */ c50(int i) {
        this.a = i;
    }

    @Override // jt3
    public final int a(Context context, String str, boolean z) {
        return 0;
    }

    @Override // jt3
    public final int b(Context context, String str) {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(xhc xhcVar, SharedPreferences.Editor editor, long j, long j2, int i) {
        String str;
        String str2;
        String str3;
        xhc xhcVar2;
        String str4;
        if (xhcVar == null) {
            return;
        }
        if (j != 0) {
            String r = is7.r(j, j2, true);
            str = b50.i("sound_", r);
            str3 = b50.i("sound_path_", r);
            str2 = b50.i("sound_document_id_", r);
        } else if (i == 0) {
            str = "GroupSound";
            str2 = "GroupSoundDocId";
            str3 = "GroupSoundPath";
        } else if (i == 3) {
            str = "StoriesSound";
            str2 = "StoriesSoundDocId";
            str3 = "StoriesSoundPath";
        } else if (i == 1) {
            str = "GlobalSound";
            str2 = "GlobalSoundDocId";
            str3 = "GlobalSoundPath";
        } else if (i == 4 || i == 5) {
            str = "ReactionSound";
            str2 = "ReactionSoundDocId";
            str3 = "ReactionSoundPath";
        } else {
            str = "ChannelSound";
            str2 = "ChannelSoundDocId";
            str3 = "ChannelSoundPath";
        }
        String str5 = str3;
        String str6 = str;
        String str7 = str2;
        if (xhcVar instanceof zhc) {
            zhc zhcVar = (zhc) xhcVar;
            if ("Default".equalsIgnoreCase(zhcVar.data)) {
                xhcVar2 = new yhc();
            } else if ("NoSound".equalsIgnoreCase(zhcVar.data)) {
                xhcVar2 = new aic();
            } else {
                String str8 = zhcVar.title;
                if (str8 != null) {
                    try {
                        RingtoneManager ringtoneManager = new RingtoneManager(a.b);
                        ringtoneManager.setType(2);
                        Cursor cursor = ringtoneManager.getCursor();
                        while (cursor.moveToNext()) {
                            String string = cursor.getString(1);
                            str4 = cursor.getString(2) + "/" + cursor.getString(0);
                            if (str8.equalsIgnoreCase(string)) {
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        xc4.g(th, true);
                    }
                }
                str4 = null;
                if (str4 == null) {
                    return;
                } else {
                    zhcVar.data = str4;
                }
            }
            if (!(xhcVar2 instanceof yhc)) {
                editor.putString(str6, "Default");
                editor.putString(str5, "Default");
                editor.remove(str7);
                return;
            }
            if (xhcVar2 instanceof aic) {
                editor.putString(str6, "NoSound");
                editor.putString(str5, "NoSound");
                editor.remove(str7);
                return;
            } else {
                if (xhcVar2 instanceof zhc) {
                    zhc zhcVar2 = (zhc) xhcVar2;
                    editor.putString(str6, zhcVar2.title);
                    editor.putString(str5, zhcVar2.data);
                    editor.remove(str7);
                    return;
                }
                if (xhcVar2 instanceof bic) {
                    bic bicVar = (bic) xhcVar2;
                    editor.putLong(str7, bicVar.id);
                    ut6.e0(this.a).D0.g(true);
                    ut6.e0(this.a).D0.c(bicVar.id);
                    return;
                }
                return;
            }
        }
        xhcVar2 = xhcVar;
        if (!(xhcVar2 instanceof yhc)) {
        }
    }

    public final SharedPreferences d() {
        return rd7.w1(this.a).c4;
    }

    public final int e(int i, long j, long j2, String str) {
        String r = is7.r(j, j2, true);
        SharedPreferences d = d();
        StringBuilder sb = new StringBuilder(str);
        sb.append(r);
        return d.contains(sb.toString()) ? tm6.j(str, r, d(), i) : tm6.j(str, is7.r(j, 0L, true), d(), i);
    }

    public final long f(long j, long j2) {
        String r = is7.r(j, j2, true);
        if (d().contains("sound_document_id_" + r)) {
            return d().getLong("sound_document_id_" + r, 0L);
        }
        String r2 = is7.r(j, 0L, true);
        return d().getLong("sound_document_id_" + r2, 0L);
    }

    public final boolean g(long j, long j2) {
        String r = is7.r(j, j2, false);
        if (d().contains("custom_" + r)) {
            return d().getBoolean("custom_" + r, false);
        }
        String r2 = is7.r(j, 0L, false);
        return d().getBoolean("custom_" + r2, false);
    }

    public final String h(long j, long j2) {
        String r = is7.r(j, j2, false);
        if (d().contains("sound_path_" + r)) {
            return d().getString("sound_path_" + r, null);
        }
        String r2 = is7.r(j, 0L, false);
        return d().getString("sound_path_" + r2, null);
    }
}

// default package

import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.RingtoneManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jv7 {
    public final int a;

    public jv7(int i) {
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fjc fjcVar, SharedPreferences.Editor editor, long j, long j2, int i) {
        String str;
        String str2;
        String str3;
        fjc fjcVar2;
        String str4;
        if (fjcVar == null) {
            return;
        }
        if (j != 0) {
            String r = vu7.r(j, j2, true);
            str = c50.i("sound_", r);
            str3 = c50.i("sound_path_", r);
            str2 = c50.i("sound_document_id_", r);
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
        if (fjcVar instanceof hjc) {
            hjc hjcVar = (hjc) fjcVar;
            if ("Default".equalsIgnoreCase(hjcVar.data)) {
                fjcVar2 = new gjc();
            } else if ("NoSound".equalsIgnoreCase(hjcVar.data)) {
                fjcVar2 = new ijc();
            } else {
                String str8 = hjcVar.title;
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
                        qe4.g(th, true);
                    }
                }
                str4 = null;
                if (str4 == null) {
                    return;
                } else {
                    hjcVar.data = str4;
                }
            }
            if (!(fjcVar2 instanceof gjc)) {
                editor.putString(str6, "Default");
                editor.putString(str5, "Default");
                editor.remove(str7);
                return;
            }
            if (fjcVar2 instanceof ijc) {
                editor.putString(str6, "NoSound");
                editor.putString(str5, "NoSound");
                editor.remove(str7);
                return;
            } else {
                if (fjcVar2 instanceof hjc) {
                    hjc hjcVar2 = (hjc) fjcVar2;
                    editor.putString(str6, hjcVar2.title);
                    editor.putString(str5, hjcVar2.data);
                    editor.remove(str7);
                    return;
                }
                if (fjcVar2 instanceof jjc) {
                    jjc jjcVar = (jjc) fjcVar2;
                    editor.putLong(str7, jjcVar.id);
                    cw6.e0(this.a).D0.g(true);
                    cw6.e0(this.a).D0.c(jjcVar.id);
                    return;
                }
                return;
            }
        }
        fjcVar2 = fjcVar;
        if (!(fjcVar2 instanceof gjc)) {
        }
    }

    public final SharedPreferences b() {
        return gg7.w1(this.a).c4;
    }

    public final int c(int i, long j, long j2, String str) {
        String r = vu7.r(j, j2, true);
        SharedPreferences b = b();
        StringBuilder sb = new StringBuilder(str);
        sb.append(r);
        return b.contains(sb.toString()) ? zo6.i(str, r, b(), i) : zo6.i(str, vu7.r(j, 0L, true), b(), i);
    }

    public final long d(long j, long j2) {
        String r = vu7.r(j, j2, true);
        if (b().contains("sound_document_id_" + r)) {
            return b().getLong("sound_document_id_" + r, 0L);
        }
        String r2 = vu7.r(j, 0L, true);
        return b().getLong("sound_document_id_" + r2, 0L);
    }

    public final boolean e(long j, long j2) {
        String r = vu7.r(j, j2, false);
        if (b().contains("custom_" + r)) {
            return b().getBoolean("custom_" + r, false);
        }
        String r2 = vu7.r(j, 0L, false);
        return b().getBoolean("custom_" + r2, false);
    }

    public final String f(long j, long j2) {
        String r = vu7.r(j, j2, false);
        if (b().contains("sound_path_" + r)) {
            return b().getString("sound_path_" + r, null);
        }
        String r2 = vu7.r(j, 0L, false);
        return b().getString("sound_path_" + r2, null);
    }
}

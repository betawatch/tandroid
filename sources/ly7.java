// default package

import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.RingtoneManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ly7 {
    public final int a;

    public ly7(int i) {
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(pgc pgcVar, SharedPreferences.Editor editor, long j, long j2, int i) {
        String str;
        String str2;
        String str3;
        pgc pgcVar2;
        String str4;
        if (pgcVar == null) {
            return;
        }
        if (j != 0) {
            String p = xx7.p(j, j2, true);
            str = h50.i("sound_", p);
            str3 = h50.i("sound_path_", p);
            str2 = h50.i("sound_document_id_", p);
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
        if (pgcVar instanceof rgc) {
            rgc rgcVar = (rgc) pgcVar;
            if ("Default".equalsIgnoreCase(rgcVar.data)) {
                pgcVar2 = new qgc();
            } else if ("NoSound".equalsIgnoreCase(rgcVar.data)) {
                pgcVar2 = new sgc();
            } else {
                String str8 = rgcVar.title;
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
                        tg4.g(th, true);
                    }
                }
                str4 = null;
                if (str4 == null) {
                    return;
                } else {
                    rgcVar.data = str4;
                }
            }
            if (!(pgcVar2 instanceof qgc)) {
                editor.putString(str6, "Default");
                editor.putString(str5, "Default");
                editor.remove(str7);
                return;
            }
            if (pgcVar2 instanceof sgc) {
                editor.putString(str6, "NoSound");
                editor.putString(str5, "NoSound");
                editor.remove(str7);
                return;
            } else {
                if (pgcVar2 instanceof rgc) {
                    rgc rgcVar2 = (rgc) pgcVar2;
                    editor.putString(str6, rgcVar2.title);
                    editor.putString(str5, rgcVar2.data);
                    editor.remove(str7);
                    return;
                }
                if (pgcVar2 instanceof tgc) {
                    tgc tgcVar = (tgc) pgcVar2;
                    editor.putLong(str7, tgcVar.id);
                    sy6.e0(this.a).D0.g(true);
                    sy6.e0(this.a).D0.c(tgcVar.id);
                    return;
                }
                return;
            }
        }
        pgcVar2 = pgcVar;
        if (!(pgcVar2 instanceof qgc)) {
        }
    }

    public final SharedPreferences b() {
        return gj7.w1(this.a).c4;
    }

    public final int c(int i, long j, long j2, String str) {
        String p = xx7.p(j, j2, true);
        SharedPreferences b = b();
        StringBuilder sb = new StringBuilder(str);
        sb.append(p);
        return b.contains(sb.toString()) ? ss6.h(str, p, b(), i) : ss6.h(str, xx7.p(j, 0L, true), b(), i);
    }

    public final long d(long j, long j2) {
        String p = xx7.p(j, j2, true);
        if (b().contains("sound_document_id_" + p)) {
            return b().getLong("sound_document_id_" + p, 0L);
        }
        String p2 = xx7.p(j, 0L, true);
        return b().getLong("sound_document_id_" + p2, 0L);
    }

    public final boolean e(long j, long j2) {
        String p = xx7.p(j, j2, false);
        if (b().contains("custom_" + p)) {
            return b().getBoolean("custom_" + p, false);
        }
        String p2 = xx7.p(j, 0L, false);
        return b().getBoolean("custom_" + p2, false);
    }

    public final String f(long j, long j2) {
        String p = xx7.p(j, j2, false);
        if (b().contains("sound_path_" + p)) {
            return b().getString("sound_path_" + p, null);
        }
        String p2 = xx7.p(j, 0L, false);
        return b().getString("sound_path_" + p2, null);
    }
}

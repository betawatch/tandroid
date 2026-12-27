// default package

import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.RingtoneManager;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d58 {
    public final int a;

    public d58(int i) {
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(u4c u4cVar, SharedPreferences.Editor editor, long j, long j2, int i) {
        String str;
        String str2;
        String str3;
        u4c u4cVar2;
        String str4;
        if (u4cVar == null) {
            return;
        }
        if (j != 0) {
            String p = o48.p(j, j2, true);
            str = w50.i("sound_", p);
            str3 = w50.i("sound_path_", p);
            str2 = w50.i("sound_document_id_", p);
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
        if (u4cVar instanceof w4c) {
            w4c w4cVar = (w4c) u4cVar;
            if ("Default".equalsIgnoreCase(w4cVar.data)) {
                u4cVar2 = new v4c();
            } else if ("NoSound".equalsIgnoreCase(w4cVar.data)) {
                u4cVar2 = new x4c();
            } else {
                String str8 = w4cVar.title;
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
                        lk4.g(th, true);
                    }
                }
                str4 = null;
                if (str4 == null) {
                    return;
                } else {
                    w4cVar.data = str4;
                }
            }
            if (!(u4cVar2 instanceof v4c)) {
                editor.putString(str6, "Default");
                editor.putString(str5, "Default");
                editor.remove(str7);
                return;
            }
            if (u4cVar2 instanceof x4c) {
                editor.putString(str6, "NoSound");
                editor.putString(str5, "NoSound");
                editor.remove(str7);
                return;
            } else {
                if (u4cVar2 instanceof w4c) {
                    w4c w4cVar2 = (w4c) u4cVar2;
                    editor.putString(str6, w4cVar2.title);
                    editor.putString(str5, w4cVar2.data);
                    editor.remove(str7);
                    return;
                }
                if (u4cVar2 instanceof y4c) {
                    y4c y4cVar = (y4c) u4cVar2;
                    editor.putLong(str7, y4cVar.id);
                    c57.e0(this.a).D0.g(true);
                    c57.e0(this.a).D0.c(y4cVar.id);
                    return;
                }
                return;
            }
        }
        u4cVar2 = u4cVar;
        if (!(u4cVar2 instanceof v4c)) {
        }
    }

    public final SharedPreferences b() {
        return wp7.w1(this.a).c4;
    }

    public final int c(int i, long j, long j2, String str) {
        String p = o48.p(j, j2, true);
        SharedPreferences b = b();
        StringBuilder sb = new StringBuilder(str);
        sb.append(p);
        return b.contains(sb.toString()) ? cz6.g(str, p, b(), i) : cz6.g(str, o48.p(j, 0L, true), b(), i);
    }

    public final long d(long j, long j2) {
        String p = o48.p(j, j2, true);
        if (b().contains("sound_document_id_" + p)) {
            return b().getLong("sound_document_id_" + p, 0L);
        }
        String p2 = o48.p(j, 0L, true);
        return b().getLong("sound_document_id_" + p2, 0L);
    }

    public final boolean e(long j, long j2) {
        String p = o48.p(j, j2, false);
        if (b().contains("custom_" + p)) {
            return b().getBoolean("custom_" + p, false);
        }
        String p2 = o48.p(j, 0L, false);
        return b().getBoolean("custom_" + p2, false);
    }

    public final String f(long j, long j2) {
        String p = o48.p(j, j2, false);
        if (b().contains("sound_path_" + p)) {
            return b().getString("sound_path_" + p, null);
        }
        String p2 = o48.p(j, 0L, false);
        return b().getString("sound_path_" + p2, null);
    }
}

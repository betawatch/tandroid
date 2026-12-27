package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        vk2 vk2Var = new vk2();
        vk2Var.a = new ArrayList();
        vk2Var.g = new fv6();
        vk2Var.h = new fv6();
        vk2Var.b = applicationContext;
        ord.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        vk2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            vk2Var.d = k5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        vk2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || vk2Var.d == null;
        return vk2Var;
    }
}

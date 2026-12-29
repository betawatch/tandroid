package org.telegram.messenger;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViewsService;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ChatsWidgetService extends RemoteViewsService {
    @Override // android.widget.RemoteViewsService
    public final RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Context applicationContext = getApplicationContext();
        ji2 ji2Var = new ji2();
        ji2Var.a = new ArrayList();
        ji2Var.g = new sp6();
        ji2Var.h = new sp6();
        ji2Var.b = applicationContext;
        yle.Q(applicationContext);
        int intExtra = intent.getIntExtra("appWidgetId", 0);
        ji2Var.c = intExtra;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shortcut_widget", 0);
        int i = sharedPreferences.getInt("account" + intExtra, -1);
        if (i >= 0) {
            ji2Var.d = j5.a(i);
        }
        StringBuilder sb = new StringBuilder("deleted");
        sb.append(intExtra);
        ji2Var.i = sharedPreferences.getBoolean(sb.toString(), false) || ji2Var.d == null;
        return ji2Var;
    }
}

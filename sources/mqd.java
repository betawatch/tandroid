// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class mqd extends TLObject {
    public long bot_id;
    public boolean can_save_credentials;
    public String description;
    public long form_id;
    public z6c invoice;
    public vpb native_params;
    public String native_provider;
    public boolean password_missing;
    public scd photo;
    public long provider_id;
    public wlc saved_info;
    public String title;
    public String url;
    public ArrayList<vlc> additional_methods = new ArrayList<>();
    public ArrayList<xlc> saved_credentials = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();
}

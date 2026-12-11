// default package

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class db1 implements r26, Serializable {
    public static final Object NO_RECEIVER = cb1.a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient r26 reflected;
    private final String signature;

    public db1(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // r26
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // r26
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public r26 compute() {
        r26 r26Var = this.reflected;
        if (r26Var != null) {
            return r26Var;
        }
        r26 computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public r26 computeReflected() {
        mg9.a.getClass();
        return this;
    }

    @Override // q26
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public s26 getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (!this.isTopLevel) {
            return mg9.a(cls);
        }
        mg9.a.getClass();
        return new v18(cls);
    }

    @Override // r26
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public abstract r26 getReflected();

    @Override // r26
    public w26 getReturnType() {
        getReflected().getReturnType();
        return null;
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // r26
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // r26
    public x26 getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // r26
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // r26
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // r26
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
